package com.nozomi.system_api.entity;


import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "success_story")
public class SuccessStory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "property_id", length = 80)
    private String propertyId;

    @Column(name = "title")
    private String title;

    @Column(name = "rating")
    private int rating;

    @Column(name = "story", columnDefinition = "TEXT")
    private String story;

    @Column(name = "active_status", columnDefinition = "TINYINT")
    private boolean activeStatus;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    private ApplicationUser applicationUser;


}
