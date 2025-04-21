package com.nozomi.system_api.api;

import com.nozomi.system_api.dto.request.RequestApplicationUserByAdminDTO;
import com.nozomi.system_api.service.ApplicationUserService;
import com.nozomi.system_api.util.StandardResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/test/admin")
public class AdminController {

    private final ApplicationUserService applicationUserService;

    @PostMapping
    public ResponseEntity<StandardResponseDTO> createUserByAdmin(@RequestBody RequestApplicationUserByAdminDTO dto) {

        applicationUserService.createUserByAdmin(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        StandardResponseDTO.builder()
                        .code(201)
                        .message("User created")
                        .data(null)
                        .build()
        );
    }
}
