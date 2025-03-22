package com.nozomi.system_api.api;

import com.nozomi.system_api.dto.request.RequestCourseDTO;
import com.nozomi.system_api.service.CourseService;
import com.nozomi.system_api.util.StandardResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/test/courses")
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ResponseEntity<StandardResponseDTO> createCourse(@ModelAttribute RequestCourseDTO dto) {
        courseService.create(dto);
        return new ResponseEntity<>(
                new StandardResponseDTO(201, "Course created", null),
                HttpStatus.CREATED
        );
    }
}
