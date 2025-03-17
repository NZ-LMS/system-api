package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.UserRole;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRoleRepository extends JpaRepository<UserRole, String> {

    @Query(value = "SELECT * FROM user_role WHERE role_name=?1 LIMIT 1",nativeQuery = true)
    public Optional<UserRole> findByRoleName(String role);

//    @Query("SELECT ur FROM user_role ur WHERE ur.roleName = :role")
//    public Optional<UserRole> findByRoleName(@Param("role") String role, Pageable pageable);

}
