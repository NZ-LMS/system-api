package com.nozomi.system_api.entity;

import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.User;

@Setter
@Getter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "application_user_avatar")
public class ApplicationUserAvatar {

    @Id
    @Column(name = "property_id", length = 75, nullable = false, unique = true)
    private String propertyId;

    @Column(name = "created_date", nullable = false)
    private String createdDate;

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
    @JoinColumn(name = "application_user_id", referencedColumnName = "user_id")
    private ApplicationUser applicationUser;
}
