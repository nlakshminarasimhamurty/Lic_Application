package com.example.lic.services;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

@Service
public class EmailService {

    private final JavaMailSender mailSender;
    private final String fromAddress;

    public EmailService(JavaMailSender mailSender, @Value("${spring.mail.username:}") String fromAddress) {
        this.mailSender = mailSender;
        this.fromAddress = fromAddress;
    }

    public void sendInstallmentAlert(String to, String holderName, String policyNumber, double instalmentAmount, int instalmentDuration) {
        if (to == null || to.isBlank()) return; // no email provided
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setFrom(fromAddress);
        msg.setTo(to);
        msg.setSubject("LIC Policy Installment Due - Policy " + policyNumber);
        String body = String.format(
                "Dear %s,\n\nThis is a reminder that your instalment of ₹%.2f for policy %s is due now. Instalment duration: %d months.\n\nPlease take necessary action.\n\nRegards,\nLIC Policy Team",
                holderName == null ? "Customer" : holderName,
                instalmentAmount,
                policyNumber,
                instalmentDuration
        );
        msg.setText(body);
        mailSender.send(msg);
    }
}
