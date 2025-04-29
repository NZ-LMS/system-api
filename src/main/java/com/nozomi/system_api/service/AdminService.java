package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestAdminDTO;

public interface AdminService {

    void update(RequestAdminDTO adminDTO, String adminId);
    void changeStatus(String adminId);

}
