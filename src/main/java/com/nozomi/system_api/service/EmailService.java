package com.nozomi.system_api.service;


public interface EmailService {

    boolean sendPasswordResetVerificationCode(String toEmail, String subject, String otp);

    boolean sendCourseEnrollmentSuccessEmail(String toEmail, String subject, String courseName, String startDate, String duration);
}

