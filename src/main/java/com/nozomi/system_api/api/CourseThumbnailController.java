package com.nozomi.system_api.api;

import com.nozomi.system_api.service.CourseThumbnailService;
import com.nozomi.system_api.util.StandardResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/course-thumbnail")
public class CourseThumbnailController {

    private final CourseThumbnailService courseThumbnailService;

    @PostMapping
    public ResponseEntity<StandardResponseDTO> createCourseThumbnail(@RequestParam("courseThumbnail") MultipartFile courseThumbnail, String courseId) {
        courseThumbnailService.create(courseThumbnail, courseId);
        return new ResponseEntity<>(
                new StandardResponseDTO(201,"Thumbnail created",null),
                HttpStatus.CREATED
        );
    }

}
