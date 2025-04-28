package com.nozomi.system_api.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseCourseDTO {
    private String propertyId;
    private String name;
    private String description;
    private int duration;
    private BigDecimal price;
    private Boolean activeStatus;
    private String introVideoUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private String courseLevel;
    private String courseThumbnail;
    private List<ResponsePrerequisitesCourseDTO> prerequisites;
    private List<ResponseIntakeDTO> intakes;
    private ResponseIntakeDTO latestIntake;
//    private List<ResponseCourseStageDTO> courseStages;
}
