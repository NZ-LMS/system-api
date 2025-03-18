package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.entity.UserRole;
import com.nozomi.system_api.repository.UserRoleRepository;
import com.nozomi.system_api.service.ApplicationUserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class ApplicationUserRoleServiceImpl implements ApplicationUserRoleService {

    private final UserRoleRepository userRoleRepository;

    @Override
    public void initializeRoles() {
        List<UserRole> applicationUserRoles
                = userRoleRepository.findAll();
        if(applicationUserRoles.isEmpty()){

            UserRole admin = UserRole.builder()
                    .roleId(UUID.randomUUID().toString())
                    .roleName("ADMIN")
                    .build();

            UserRole student = UserRole.builder()
                    .roleId(UUID.randomUUID().toString())
                    .roleName("STUDENT")
                    .build();

            UserRole trainer = UserRole.builder()
                    .roleId(UUID.randomUUID().toString())
                    .roleName("TRAINER")
                    .build();

            userRoleRepository.saveAll(List.of(admin,student,trainer));
        }
    }
}
