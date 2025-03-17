package com.nozomi.system_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "user_role")
public class UserRole {

    @Id
    @Column(name="role_id")
    private String roleId;

    @Column(name = "role_name", unique = true)
    private String roleName;

    @ManyToMany(mappedBy = "roles")
    private Set<ApplicationUser> users;
}
