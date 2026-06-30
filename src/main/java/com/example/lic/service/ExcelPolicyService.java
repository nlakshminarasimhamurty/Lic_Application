package com.example.lic.service;

import com.example.lic.model.Policy;
import com.example.lic.utils.ExcelUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static com.example.lic.utils.ExcelUtils.readAllPolicies;

@Service
public class ExcelPolicyService {

    private final Path excelPath;

    public ExcelPolicyService(@Value("${policies.excel.path:policies.xlsx}") String path) {
        this.excelPath = Paths.get(path).toAbsolutePath();
    }

    public void addPolicy(Policy p) throws IOException {
        // synchronized handled inside ExcelUtils
        ExcelUtils.appendPolicy(excelPath, p);
    }

    public List<Policy> getAllPolicies() throws IOException {
        return readAllPolicies(excelPath);
    }
    public Path getExcelPath() {
        return excelPath;
    }


    /**
     * Filter policies by optional criteria. Any absent Optional means "no filter" for that field.
     */
    public List<Policy> filterPolicies(Optional<String> name,
                                       Optional<String> policyNumber,
                                       Optional<String> phone,
                                       Optional<String> aadhar,
                                       Optional<String> pan,
                                       Optional<String>  instalmentDuration) throws IOException {

        List<Policy> all = getAllPolicies();

        // Build predicates for each optional filter
        List<Predicate<Policy>> predicates = new ArrayList<>();

        name.filter(s -> !s.isBlank())
                .map(String::toLowerCase)
                .ifPresent(n -> predicates.add(p -> safeString(p.getPolicyHolderName()).toLowerCase().contains(n)));

        policyNumber.filter(s -> !s.isBlank())
                .map(String::toLowerCase)
                .ifPresent(pn -> predicates.add(p -> safeString(p.getPolicyNumber()).toLowerCase().contains(pn)));

        phone.filter(s -> !s.isBlank())
                .ifPresent(ph -> predicates.add(p -> safeString(p.getPhoneNumber()).contains(ph)));

        aadhar.filter(s -> !s.isBlank())
                .ifPresent(a -> predicates.add(p -> safeString(p.getAadharCardNumber()).contains(a)));

        pan.filter(s -> !s.isBlank())
                .map(String::toLowerCase)
                .ifPresent(pa -> predicates.add(p -> safeString(p.getPanCardNumber()).toLowerCase().contains(pa)));

        instalmentDuration.filter(s -> !s.isBlank())
                .map(String::toLowerCase)
                .ifPresent(v -> predicates.add(p -> safeString(
                        p.getInstalmentDuration() == null ? "" : p.getInstalmentDuration().toString()
                ).toLowerCase().contains(v)));



        // If no predicates, return all
        if (predicates.isEmpty()) {
            return all;
        }

        // Combine predicates
        Predicate<Policy> combined = predicates.stream()
                .reduce(p -> true, Predicate::and);

        return all.stream()
                .filter(combined)
                .collect(Collectors.toList());
    }

    /**
     * Compute total instalment amount safely:
     * For each policy: (instalmentAmount or 0.0) * (instalmentDuration or 0)
     * Sum across policies.
     */
    public double computeTotalInstalmentAmount(List<Policy> policies) {
        if (policies == null || policies.isEmpty()) return 0.0;

        return policies.stream()
                .mapToDouble(p -> {
                    double amount = p.getInstalmentAmount() == null ? 0.0 : p.getInstalmentAmount();
                    int duration = p.getInstalmentDuration() == null ? 0 : p.getInstalmentDuration();
                    return amount * duration;
                })
                .sum();
    }

    public double computeTotalSumAssured(List<Policy> policies) {
        double total = 0.0;
        if (policies == null) return total;
        for (Policy p : policies) {
            if (p.getSumAssured() != null) {
                total += p.getSumAssured();
            }
        }
        return total;
    }

    // Helper to avoid NPE when reading string fields
    private static String safeString(String s) {
        return s == null ? "" : s;
    }
    public Optional<Policy> findByPolicyNumber(Path path, String policyNumber) throws IOException {
        return ExcelUtils.readAllPolicies(path).stream()
                .filter(p -> p.getPolicyNumber().equalsIgnoreCase(policyNumber))
                .findFirst();
    }

    public void updatePolicy(String oldPolicyNumber, Policy updatedPolicy) throws IOException {
        List<Policy> allPolicies = getAllPolicies();
        List<Policy> updated = new ArrayList<>();
        
        for (Policy p : allPolicies) {
            if (p.getPolicyNumber().equalsIgnoreCase(oldPolicyNumber)) {
                updated.add(updatedPolicy);
            } else {
                updated.add(p);
            }
        }
        
        ExcelUtils.overwriteAllPolicies(excelPath, updated);
    }

}
