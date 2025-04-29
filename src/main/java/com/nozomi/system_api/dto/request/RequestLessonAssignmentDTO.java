package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.CourseStageContent;
import com.nozomi.system_api.entity.enums.LessonAssignmentStatusTypes;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class RequestLessonAssignmentDTO {
    @NotBlank(message = "title must not be empty")
    private String title;

    @NotBlank(message = "description must not be empty")
    private String description;

    private int time;

    private int passValue;

    private boolean backwardAvailable;

    private boolean halfMarksForMultipleAnswers;

    @NotNull(message = "status type must not be empty")
    private LessonAssignmentStatusTypes statusType; // UPCOMING, PENDING, ACTIVATED, CLOSED
}
