package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.AssignmentQuestionImage;
import com.nozomi.system_api.entity.AssignmentQuestionRecording;
import com.nozomi.system_api.entity.LessonAssignment;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class RequestAssignmentQuestionDTO {
    private String paragraph;
    private List<RequestAssignmentSubQuestionDTO> subQuestions;
}
