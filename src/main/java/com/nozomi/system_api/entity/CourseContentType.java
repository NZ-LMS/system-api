package com.nozomi.system_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "course_stage_type")
public class CourseContentType {

    @Id
    @Column(name = "property_id", length = 75, nullable = false, unique = true)
    private String propertyId;

    @Column(name = "stage_type")
    private String stageType;

    @OneToMany(mappedBy = "courseContentType", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CourseStage> courseStages = new HashSet<>();
}
