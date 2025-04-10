package com.nozomi.system_api.api;

import com.nozomi.system_api.dto.request.RequestApplicationUserDTO;
import com.nozomi.system_api.dto.request.RequestApplicationUserPasswordResetDTO;
import com.nozomi.system_api.service.impl.ApplicationUserServiceImpl;
import com.nozomi.system_api.util.StandardResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class ApplicationUserController {

    private final ApplicationUserServiceImpl applicationUserService;



    @PostMapping("/visitor/register")
    public ResponseEntity<StandardResponseDTO> register(@RequestBody RequestApplicationUserDTO dto) {
        applicationUserService.create(dto);
        return new ResponseEntity<>(
                new StandardResponseDTO(201, "User created", null),
                HttpStatus.CREATED
        );
    }

    @PostMapping(path = {"/forgot-password-request-code"}, params = {"email"})
    public ResponseEntity<StandardResponseDTO> forgotPasswordSendVerificationCode(@RequestParam String email){

        applicationUserService.forgotPasswordSendVerificationCode(email);
        return new ResponseEntity<>(
                new StandardResponseDTO(201, "Password reset verification code has been sent", null),
                HttpStatus.CREATED
        );
    }

    @PostMapping(path = {"/verify-reset"}, params = {"otp", "email"})
    public ResponseEntity<StandardResponseDTO> resetPassword(@RequestParam String otp, @RequestParam String email) {
        boolean isVerified = applicationUserService.verifyReset(otp, email);
        return new ResponseEntity<>(
                new StandardResponseDTO(
                        isVerified?200:400,
                        isVerified?"Reset your password":"Invalid OTP. Please enter the correct code to verify your email address.",
                        isVerified
                ),
                isVerified?HttpStatus.OK:HttpStatus.BAD_REQUEST
        );
    }

    @PostMapping(path = {"/reset-password"})
    public ResponseEntity<StandardResponseDTO> passwordReset(
            @RequestBody RequestApplicationUserPasswordResetDTO dto) {
        return new ResponseEntity<>(
                new StandardResponseDTO(
                        200, "Password reset completed successfully",  applicationUserService.passwordReset(dto)),
                HttpStatus.OK
        );
    }

    @GetMapping("/{username}")
    public ResponseEntity<StandardResponseDTO> getApplicationUserByUsername(@PathVariable String username) {
        return new ResponseEntity<>(
                new StandardResponseDTO(
                        200, "Application User Found",  applicationUserService.getApplicationUserByUsername(username)),
                HttpStatus.OK
        );
    }



}
