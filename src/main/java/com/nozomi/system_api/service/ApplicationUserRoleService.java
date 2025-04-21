package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.request.RequestApplicationRoleDTO;
import com.nozomi.system_api.dto.response.ResponseApplicationUserRoleDTO;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Validated
public interface ApplicationUserRoleService {
    public void initializeRoles();

    void create(RequestApplicationRoleDTO requestApplicationRoleDTO);
    void update(RequestApplicationRoleDTO requestApplicationRoleDTO, String roleId);
    void delete(String roleId);

    List<ResponseApplicationUserRoleDTO> findAll();
}
