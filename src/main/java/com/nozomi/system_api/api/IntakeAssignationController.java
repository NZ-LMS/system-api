package com.nozomi.system_api.api;

import com.nozomi.system_api.dto.request.RequestInstructorIntakeAssignationDTO;
import com.nozomi.system_api.service.InstructorIntakeAssignationService;
import com.nozomi.system_api.util.StandardResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/test/intake-assignations")
@RequiredArgsConstructor
public class IntakeAssignationController {

    private final InstructorIntakeAssignationService instructorIntakeAssignationService;

    @PostMapping
    public ResponseEntity<StandardResponseDTO> assignIntakeToInstructor(
            @RequestBody RequestInstructorIntakeAssignationDTO dto) {

        instructorIntakeAssignationService.create(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(StandardResponseDTO.builder()
                        .code(201)
                        .message("Intake assigned to instructor successfully")
                        .data(null)
                        .build());
    }

    @PutMapping("/{instructorId}/{intakeId}")
    public ResponseEntity<StandardResponseDTO> updateAssignation(
            @RequestBody RequestInstructorIntakeAssignationDTO dto,
            @PathVariable String instructorId,
            @PathVariable String intakeId) {

        instructorIntakeAssignationService.update(dto, instructorId, intakeId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(StandardResponseDTO.builder()
                        .code(200)
                        .message("Assignation updated successfully")
                        .data(null)
                        .build());
    }

    @DeleteMapping("/{instructorId}/{intakeId}")
    public ResponseEntity<StandardResponseDTO> deleteAssignation(
            @PathVariable String instructorId,
            @PathVariable String intakeId) {

        instructorIntakeAssignationService.delete(instructorId, intakeId);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body(StandardResponseDTO.builder()
                        .code(204)
                        .message("Assignation deleted successfully")
                        .data(null)
                        .build());
    }

    @GetMapping
    public ResponseEntity<StandardResponseDTO> getAllAssignations(
            @RequestParam(defaultValue = "") String searchText,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {

        return ResponseEntity
                .ok(StandardResponseDTO.builder()
                        .code(200)
                        .message("Assignations fetched successfully")
                        .data(instructorIntakeAssignationService.findAll(searchText, pageNumber, pageSize))
                        .build());
    }

    @PatchMapping("/{instructorId}/{intakeId}")
    public ResponseEntity<StandardResponseDTO> changeAssignationStatus(
            @PathVariable String instructorId,
            @PathVariable String intakeId) {

        instructorIntakeAssignationService.changeStatus(instructorId, intakeId);

        return ResponseEntity
                .ok(StandardResponseDTO.builder()
                        .code(200)
                        .message("Assignations status changed")
                        .data(null)
                        .build()
                );
    }
}
