package com.nozomi.system_api.api;

import com.nozomi.system_api.dto.request.RequestApplicationUserDTO;
import com.nozomi.system_api.service.impl.ApplicationUserServiceImpl;
import com.nozomi.system_api.util.StandardResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class ApplicationUserController {

    private final ApplicationUserServiceImpl applicationUserService;


    @PostMapping("/visitor/register")
    public ResponseEntity<StandardResponseDTO> register(@RequestBody RequestApplicationUserDTO dto) throws IOException {
        applicationUserService.create(dto);
        return new ResponseEntity<>(
                new StandardResponseDTO(201, "User created", null),
                HttpStatus.CREATED
        );
    }
}
