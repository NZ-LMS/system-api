package com.nozomi.system_api.api;

import com.nozomi.system_api.dto.request.RequestIntakeInstalmentDTO;
import com.nozomi.system_api.dto.response.ResponseIntakeInstallmentDTO;
import com.nozomi.system_api.service.IntakeInstalmentService;
import com.nozomi.system_api.util.StandardResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/intake-installments")
@RequiredArgsConstructor
public class IntakeInstallmentController {

    private final IntakeInstalmentService installmentService;

    @PostMapping
    public ResponseEntity<StandardResponseDTO> createInstallment(@Valid @RequestBody RequestIntakeInstalmentDTO dto) {
        installmentService.create(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(StandardResponseDTO.builder()
                        .code(201)
                        .message("Installment created successfully")
                        .data(null)
                        .build());
    }

    @PutMapping("/{installmentId}")
    public ResponseEntity<StandardResponseDTO> updateInstallment(@Valid @RequestBody RequestIntakeInstalmentDTO dto,
                                                                 @PathVariable String installmentId) {
        installmentService.update(dto, installmentId);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(StandardResponseDTO.builder()
                        .code(201)
                        .message("Installment updated successfully")
                        .data(null)
                        .build());
    }

    @DeleteMapping("/{installmentId}")
    public ResponseEntity<StandardResponseDTO> deleteInstallment(@PathVariable String installmentId) {
        installmentService.delete(installmentId);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body(StandardResponseDTO.builder()
                        .code(204)
                        .message("Installment deleted successfully")
                        .data(null)
                        .build());
    }

    @PatchMapping("/change-status/{installmentId}")
    public ResponseEntity<StandardResponseDTO> changeStatus(@PathVariable String installmentId) {
        installmentService.changeStatus(installmentId);
        return ResponseEntity
                .ok(StandardResponseDTO.builder()
                        .code(200)
                        .message("Installment status changed successfully")
                        .data(null)
                        .build());
    }

    @GetMapping("/{installmentId}")
    public ResponseEntity<StandardResponseDTO> getInstallment(@PathVariable String installmentId) {
        ResponseIntakeInstallmentDTO installment = installmentService.findInstallmentById(installmentId);
        return ResponseEntity
                .ok(StandardResponseDTO.builder()
                        .code(200)
                        .message("Installment retrieved successfully")
                        .data(installment)
                        .build());
    }

    @GetMapping("/by-intake/{intakeId}")
    public ResponseEntity<StandardResponseDTO> getInstallmentsByIntake(@PathVariable String intakeId) {
        return ResponseEntity
                .ok(StandardResponseDTO.builder()
                        .code(200)
                        .message("Installments for intake retrieved successfully")
                        .data(installmentService.findInstallmentsByIntake(intakeId))
                        .build());
    }
}
