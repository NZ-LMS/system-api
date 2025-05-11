package com.nozomi.system_api.api;

import com.nozomi.system_api.service.DashboardService;
import com.nozomi.system_api.util.StandardResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/test/dashboard-details")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/student/enrolled/list/{studentId}")
    public ResponseEntity<StandardResponseDTO> getStudentDashboardDetails(@PathVariable String studentId) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        StandardResponseDTO.builder()
                                .code(200)
                                .message("Student enrolled course details found")
                                .data(dashboardService.getStudentEnrolledCourses(studentId))
                                .build()
                );
    }

    @GetMapping("/student")
    public ResponseEntity<StandardResponseDTO> getStudentDashboardDetails(@RequestParam String studentId, @RequestParam(defaultValue = "") String intakeId) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        StandardResponseDTO.builder()
                                .code(200)
                                .message("Student dashboard details found")
                                .data(dashboardService.getStudentDashboardDetail(studentId, intakeId))
                                .build()
                );
    }
}
