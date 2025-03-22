package com.nozomi.system_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class CourseHasPrerequisiteCourseKey implements Serializable {

    @Column(name = "course_id")
    private String courseId;

    @Column(name = "prerequisite_id")
    private String prerequisiteId;
}
