package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.CourseStageContent;
import com.nozomi.system_api.entity.enums.LessonAssignmentStatusTypes;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ResponseLessonAssignmentDTO {
    private String propertyId;
    private String title;
    private String description;
    private int time;
    private int passValue;
    private boolean backwardAvailable;
    private boolean halfMarksForMultipleAnswers;
    private long orderIndex;
    private Boolean finalAssignment;
    private LessonAssignmentStatusTypes statusType;
}
