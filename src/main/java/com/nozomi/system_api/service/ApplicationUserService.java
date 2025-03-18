package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestApplicationUserDTO;
import com.nozomi.system_api.dto.request.RequestApplicationUserPasswordResetDTO;
import com.nozomi.system_api.dto.response.ResponseApplicationUserDTO;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.io.IOException;

public interface ApplicationUserService extends UserDetailsService {
    public void create(RequestApplicationUserDTO dto) throws IOException;

    public void initializeAdmin() throws IOException;

    public void changeStatus(boolean status, String username, String tokenHeader);

    public ResponseApplicationUserDTO findData(String tokenHeader);

    public void forgotPasswordSendVerificationCode(String email);

    public boolean verifyReset(String otp, String email);

    public boolean passwordReset(RequestApplicationUserPasswordResetDTO dto);
}
