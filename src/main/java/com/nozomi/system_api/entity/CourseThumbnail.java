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
@Table(name = "course_thumbnail")
public class CourseThumbnail {

    @Id
    @Column(name = "property_id", length = 75, nullable = false, unique = true)
    private String propertyId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_date", nullable = false)
    private Date createdDate;

    @Lob
    @Column(name = "directory", nullable = false)
    private byte[] directory;

    @Lob
    @Column(name = "file_name", nullable = false)
    private byte[] fileName;

    @Lob
    @Column(name = "hash", nullable = false)
    private byte[] hash;

    @Lob
    @Column(name = "resource_url")
    private byte[] resourceUrl;

    @OneToOne
    @JoinColumn(name = "course_id", referencedColumnName = "property_id")
    private Course course;
}
