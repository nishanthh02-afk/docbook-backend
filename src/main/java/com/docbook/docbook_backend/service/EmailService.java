package com.docbook.docbook_backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendBookingConfirmation(String to, String patientName,
                                        String doctorName, String date, String time) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Appointment Booking Confirmation");
        message.setText(
                "Dear " + patientName + ",\n\n" +
                        "Your appointment has been booked successfully.\n\n" +
                        "Doctor: " + doctorName + "\n" +
                        "Date: " + date + "\n" +
                        "Time: " + time + "\n\n" +
                        "Please arrive 10 minutes early.\n\n" +
                        "Thank you,\nDocBook Team"
        );
        mailSender.send(message);
    }

    public void sendCancellationEmail(String to, String patientName, String doctorName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Appointment Cancellation");
        message.setText(
                "Dear " + patientName + ",\n\n" +
                        "Your appointment with Dr. " + doctorName + " has been cancelled.\n\n" +
                        "If you did not cancel this appointment, please contact us immediately.\n\n" +
                        "Thank you,\nDocBook Team"
        );
        mailSender.send(message);
    }
}