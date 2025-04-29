package com.nozomi.system_api.api;

import com.nozomi.system_api.service.AssignmentQuestionImageService;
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
@RequestMapping("/api/v1/test/assignment-questions-image")
@RequiredArgsConstructor
public class AssignmentQuestionImageController {
    private final AssignmentQuestionImageService assignmentQuestionImageService;

    @PostMapping
    public ResponseEntity<StandardResponseDTO> updateImage(
            @RequestParam MultipartFile image,
            @RequestParam String questionId
    ) {
        assignmentQuestionImageService.uploadImage(image, questionId);
        return new ResponseEntity<>(
                new StandardResponseDTO(
                        201,
                        "Question Image Uploaded Successfully",
                        null
                ),
                HttpStatus.CREATED
        );
    }
}
