package com.nozomi.system_api.dto.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestCourseStageDTO {

    private String title;
    private String description;
    private String createdDate;
    private String updatedDate;
    private String courseId;
    private String courseContentType;
}
