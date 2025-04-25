package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.CourseStage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RequestCourseStageContentDTO {


    private String title;
    private String description;
    private String courseStageId;
}
