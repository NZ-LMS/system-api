package com.nozomi.system_api.entity;


import com.nozomi.system_api.entity.enums.Gender;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "student")
public class Student {

    @Id
    @Column(name = "property_id", length = 75, nullable = false, unique = true)
    private String propertyId;

    @Column(name = "display_name", length = 100)
    private String displayName;

    @Column(name = "active_state", columnDefinition = "TINYINT", nullable = false)
    private Boolean activeState;

    @Temporal(TemporalType.DATE)
    @Column(name = "dob", columnDefinition = "DATE")
    private Date dob;

    @Column(name = "nic", length = 20)
    private String nic;

    @Column(name = "email", length = 100)
    private String email;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private ApplicationUser applicationUser;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 45)
    private Gender gender;

    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY)
    private Set<Registration> registrationHashSet= new HashSet<>();

    @OneToMany(mappedBy = "student",cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<StudentCourseStageProgress> studentCourseStageProgressHashSet = new HashSet<>();

}
