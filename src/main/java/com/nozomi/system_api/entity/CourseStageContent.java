package com.nozomi.system_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Setter
@Getter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "course_stage_content")
public class CourseStageContent {

    @Id
    @Column(name = "property_id", length = 75, nullable = false, unique = true)
    private String propertyId;

    @Column(name = "title", length = 100, nullable = false)
    private String title;

    @Column(name = "description", length = 750, nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "active_status", nullable = false, columnDefinition = "TINYINT")
    private Boolean activeStatus;

    @Column(name = "created_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdDate;

    @Column(name = "order_index", nullable = false)
    private int orderIndex;

    @ManyToOne
    @JoinColumn(name = "course_stage_id", nullable = false)
    private CourseStage courseStage;

    @OneToOne(mappedBy = "courseStageContent", cascade = CascadeType.ALL, orphanRemoval = true)
    private CourseStageContentThumbnail courseStageContentThumbnail;
}
