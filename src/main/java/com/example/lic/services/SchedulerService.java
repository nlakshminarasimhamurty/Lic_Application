package com.example.lic.services;

import com.example.lic.model.Policy;
import com.example.lic.service.ExcelPolicyService;
import com.example.lic.utils.ExcelUtils;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SchedulerService {

    private final ExcelPolicyService policyService;
    private final EmailService emailService;
    private final Path excelPath;

    @Autowired
    public SchedulerService(ExcelPolicyService policyService, EmailService emailService) {
        this.policyService = policyService;
        this.emailService = emailService;
        this.excelPath = policyService.getExcelPath();
    }

    /**
     * Runs daily at 08:00 AM server time. Adjust cron as needed.
     */
    @Scheduled(cron = "0 0 8 * * *")
    public void checkAndSendInstallmentAlerts() {
        try {
            List<Policy> all = policyService.getAllPolicies();
            LocalDate today = LocalDate.now();

            // Policies due today or earlier and having a nextInstallmentDate
            List<Policy> due = all.stream()
                    .filter(p -> p.getNextInstallmentDate() != null && !p.getNextInstallmentDate().isAfter(today))
                    .collect(Collectors.toList());

            if (due.isEmpty()) return;

            // Send emails and update nextInstallmentDate
            for (Policy p : due) {
                emailService.sendInstallmentAlert(
                        p.getPolicyHolderEmail(),
                        p.getPolicyHolderName(),
                        p.getPolicyNumber(),
                        p.getInstalmentAmount() == null ? 0.0 : p.getInstalmentAmount(),
                        p.getInstalmentDuration() == null ? 0 : p.getInstalmentDuration()
                );

                int months = p.getInstalmentDuration() == null ? 1 : p.getInstalmentDuration();
                LocalDate next = p.getNextInstallmentDate().plusMonths(months);
                p.setNextInstallmentDate(next);
            }

            // Persist updated policies back to Excel (overwrite)
            ExcelUtils.overwriteAllPolicies(excelPath, all);

        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
