package com.nozomi.system_api.api;

import com.nozomi.system_api.service.AssignmentQuestionAudioService;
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
@RequestMapping("/api/v1/test/assignment-questions-audio")
@RequiredArgsConstructor
public class AssignmentQuestionAudioController {
    private final AssignmentQuestionAudioService assignmentQuestionAudioService;

    @PostMapping
    public ResponseEntity<StandardResponseDTO> uploadAudio(
            @RequestParam MultipartFile audio,
            @RequestParam String questionId
    ) {
        assignmentQuestionAudioService.uploadImage(audio, questionId);
        return new ResponseEntity<>(
                new StandardResponseDTO(
                        201,
                        "Question Audio Upload Successfully",
                        null
                ),
                HttpStatus.CREATED
        );
    }
}
