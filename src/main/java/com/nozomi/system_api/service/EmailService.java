package com.nozomi.system_api.service;

import java.io.IOException;

public interface EmailService {

    public boolean sendPasswordResetVerificationCode(String toEmail, String subject, String otp);

}
