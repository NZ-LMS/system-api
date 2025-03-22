package com.nozomi.system_api.entity;


import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "course_has_prerequisite_course")
public class CourseHasPrerequisiteCourse {

    @EmbeddedId
    private CourseHasPrerequisiteCourseKey courseHasPrerequisiteCourseKey;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("courseId")
    @JoinColumn(name = "course_id", referencedColumnName = "property_id", insertable = false, updatable = false)
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("prerequisiteId")
    @JoinColumn(name = "prerequisite_course_id", referencedColumnName = "property_id", insertable = false, updatable = false)
    private Course prerequisiteCourse;
}
