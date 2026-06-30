package com.example.lic.controller;

import com.example.lic.model.Policy;
import com.example.lic.service.ExcelPolicyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class PolicyController {

    private final ExcelPolicyService service;
    private static final int DEFAULT_PAGE_SIZE = 15; // keep this consistent with the template

    @Autowired
    public PolicyController(ExcelPolicyService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        if (!model.containsAttribute("policy")) {
            model.addAttribute("policy", new Policy());
        }
        return "add";
    }

    @PostMapping("/add")
    public String addSubmit(@ModelAttribute("policy") @Valid Policy policy,
                            BindingResult bindingResult,
                            Model model) throws IOException {
        if (bindingResult.hasErrors()) {
            // return to the form with the same policy object so Thymeleaf can re-render errors
            model.addAttribute("policy", policy);
            return "add";
        }

        // Calculate next installment date based on current date + instalment duration (if provided)
        if (policy.getInstalmentDuration() != null) {
            policy.setNextInstallmentDate(LocalDate.now().plusMonths(policy.getInstalmentDuration()));
        }

        service.addPolicy(policy);
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String list(
            @RequestParam(name = "filterField", required = false) Optional<String> filterField,
            @RequestParam(name = "name", required = false) Optional<String> name,
            @RequestParam(name = "policyNumber", required = false) Optional<String> policyNumber,
            @RequestParam(name = "phone", required = false) Optional<String> phone,
            @RequestParam(name = "aadhar", required = false) Optional<String> aadhar,
            @RequestParam(name = "pan", required = false) Optional<String> pan,
            @RequestParam(name = "instalmentDuration", required = false) Optional<String> instalmentDuration,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "" + DEFAULT_PAGE_SIZE) int size,
            Model model) throws IOException {

        // normalize page/size
        if (page < 0) page = 0;
        if (size <= 0) size = DEFAULT_PAGE_SIZE;

        List<Policy> filtered = service.filterPolicies(name, policyNumber, phone, aadhar, pan, instalmentDuration);

        // Add filterField to model to preserve filter dropdown state
        model.addAttribute("filterField", filterField.orElse(""));
        model.addAttribute("filterName", name.orElse(""));
        model.addAttribute("filterPolicyNumber", policyNumber.orElse(""));
        model.addAttribute("filterPhone", phone.orElse(""));
        model.addAttribute("filterAadhar", aadhar.orElse(""));
        model.addAttribute("filterPan", pan.orElse(""));
        model.addAttribute("filterInstalmentDuration", instalmentDuration.orElse(""));

        // Always set policies attribute (empty list when no records) so template binding never fails
        model.addAttribute("policies", filtered == null ? List.of() : filtered);

        int totalRecords = filtered == null ? 0 : filtered.size();
        model.addAttribute("totalRecords", totalRecords);

        if (totalRecords == 0) {
            // set safe defaults used by the template
            model.addAttribute("message", "No records found");
            model.addAttribute("currentPage", 0);
            model.addAttribute("totalPages", 0);
            model.addAttribute("startRecord", 0);
            model.addAttribute("endRecord", 0);
            model.addAttribute("totalInstalment", 0.0);
            return "list";
        }

        int totalPages = (int) Math.ceil((double) totalRecords / size);
        if (page >= totalPages) page = Math.max(0, totalPages - 1);

        int start = page * size;
        int end = Math.min(start + size, totalRecords);
        List<Policy> paged = new ArrayList<>(filtered.subList(start, end));

        double totalInstalment = service.computeTotalInstalmentAmount(filtered);
        double totalSumAssuredAmount = service.computeTotalSumAssured(filtered);

        model.addAttribute("policies", paged);
        model.addAttribute("totalInstalment", totalInstalment);
        model.addAttribute("totalSumAssured", totalSumAssuredAmount);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("startRecord", start + 1);
        model.addAttribute("endRecord", end);

        return "list";
    }

    @GetMapping("/policy/{policyNumber}")
    public String viewPolicy(@PathVariable String policyNumber, Model model) throws IOException {
        Path excelPath = Paths.get("policies.xlsx");
        Optional<Policy> policyOpt = service.findByPolicyNumber(excelPath, policyNumber);
        if (policyOpt.isPresent()) {
            model.addAttribute("policy", policyOpt.get());
            return "policy-details";
        } else {
            model.addAttribute("message", "Policy not found");
            return "error";
        }
    }

    @GetMapping("/edit/{policyNumber}")
    public String editForm(@PathVariable String policyNumber, Model model) throws IOException {
        Path excelPath = Paths.get("policies.xlsx");
        Optional<Policy> policyOpt = service.findByPolicyNumber(excelPath, policyNumber);
        if (policyOpt.isPresent()) {
            model.addAttribute("policy", policyOpt.get());
            model.addAttribute("isEdit", true);
            model.addAttribute("policyNumber", policyNumber);
            return "edit";
        } else {
            model.addAttribute("message", "Policy not found");
            return "error";
        }
    }

    @PostMapping("/edit/{policyNumber}")
    public String editSubmit(@PathVariable String policyNumber,
                             @ModelAttribute("policy") @Valid Policy policy,
                             BindingResult bindingResult,
                             Model model) throws IOException {
        if (bindingResult.hasErrors()) {
            model.addAttribute("policy", policy);
            model.addAttribute("isEdit", true);
            model.addAttribute("policyNumber", policyNumber);
            return "edit";
        }

        // Calculate next installment date if duration is updated
        if (policy.getInstalmentDuration() != null) {
            policy.setNextInstallmentDate(LocalDate.now().plusMonths(policy.getInstalmentDuration()));
        }

        // Update policy in service
        service.updatePolicy(policyNumber, policy);
        return "redirect:/policy/" + policy.getPolicyNumber();
    }
}
