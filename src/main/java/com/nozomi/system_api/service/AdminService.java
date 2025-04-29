package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestAdminDTO;
import com.nozomi.system_api.dto.response.ResponseAdminDTO;

public interface AdminService {

    void update(RequestAdminDTO adminDTO, String adminId);
    void changeStatus(String adminId);

    ResponseAdminDTO getByApplicationUserId(String user);

}
