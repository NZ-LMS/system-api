package com.nozomi.system_api.dto.response;

import com.nozomi.system_api.entity.CourseStageContent;
import lombok.*;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResponseCourseStageDTO {
    private String title;
    private String description;
    private Date createdDate;
    private Date updatedDate;
    private int orderIndex;
    private Set<CourseStageContent> contentHashSet;

}
