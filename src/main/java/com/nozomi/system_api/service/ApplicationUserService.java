package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestApplicationUserDTO;
import com.nozomi.system_api.dto.request.RequestApplicationUserPasswordResetDTO;
import com.nozomi.system_api.dto.response.ResponseApplicationUserDTO;
import com.nozomi.system_api.dto.response.paginate.PaginateApplicationUserDTO;
import com.nozomi.system_api.entity.ApplicationUser;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.io.IOException;

public interface ApplicationUserService extends UserDetailsService {
     void create(RequestApplicationUserDTO dto);

     void update(RequestApplicationUserDTO dto, String userId);

     void initializeAdmin() throws IOException;

     void changeStatus(boolean status, String username, String tokenHeader);

     ResponseApplicationUserDTO findData(String tokenHeader);

     void forgotPasswordSendVerificationCode(String email);

     boolean verifyReset(String otp, String email);

     boolean passwordReset(RequestApplicationUserPasswordResetDTO dto);

     ApplicationUser findById(String userId);

     PaginateApplicationUserDTO findAll(String searchText, int pageNumber, int pageSize);

     void delete(String userId);

     ResponseApplicationUserDTO getApplicationUserByUsername(String username);

}
