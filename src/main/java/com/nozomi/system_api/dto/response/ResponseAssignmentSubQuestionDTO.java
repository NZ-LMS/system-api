package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.AssignmentQuestion;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseAssignmentSubQuestionDTO {
    private String propertyId;
    private String question;
    private Long orderIndex;
    private List<ResponseAssignmentQuestionAnswerDTO> answers;
}
