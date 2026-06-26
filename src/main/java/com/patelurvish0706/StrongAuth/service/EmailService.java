package com.patelurvish0706.StrongAuth.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.properties.mail.smtp.from}")
    private String fromEmail;

    @Async
    public void sendWelcomeMail(String toEmail, String name) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Welcome to StrongAuth");

        message.setText(
                "Hello " + name +
                        ",\n\nThanks for registering with us!" +
                        "\n\nRegards,\nStrongAuth Team");

        mailSender.send(message);
    }

    @Async
    public void sendResetOptEmail(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Password Reset OTP");
        message.setText(
                "Your Otp for Resetting password is: " + otp + "\nUse this opt to proceed with password resetting.");
        mailSender.send(message);

    }

    @Async
    public void sendOtpEmail(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Verify your email");
        message.setText(
                "Your Otp for verifying your email is: " + otp + "\nUse this opt to proceed with email verification.");
        mailSender.send(message);
    }

}