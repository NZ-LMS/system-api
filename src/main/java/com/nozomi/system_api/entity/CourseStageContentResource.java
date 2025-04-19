package com.nozomi.system_api.entity;

import com.nozomi.system_api.entity.enums.CourseStageContentResourceStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "course_stage_content_resource")
public class CourseStageContentResource {

    @Id
    @Column(name = "property_id", length = 75, nullable = false, unique = true)
    private String propertyId;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private CourseStageContentResourceStatus status;

    @OneToMany(mappedBy = "courseStageContentResource", fetch = FetchType.EAGER)
    private Set<CourseRecordingResource> recordingResources = new HashSet<>();

    @OneToMany(mappedBy = "courseStageContentResource", fetch = FetchType.EAGER)
    private Set<CourseDocumentResource> courseDocumentResources = new HashSet<>();


}
