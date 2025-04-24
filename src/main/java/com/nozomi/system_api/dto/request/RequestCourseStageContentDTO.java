package com.nozomi.system_api.dto.request;

import com.nozomi.system_api.entity.CourseStage;
import com.nozomi.system_api.entity.CourseStageContentThumbnail;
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

    private CourseStage courseStage;

    private CourseStageContentThumbnail courseStageContentThumbnail;
}
