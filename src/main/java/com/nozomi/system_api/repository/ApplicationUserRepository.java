package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.ApplicationUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ApplicationUserRepository extends JpaRepository<ApplicationUser, String> {

    @Query(value = "SELECT u FROM application_user u WHERE u.username = :username")
    Optional<ApplicationUser> findByUsername(@Param("username") String username);

    @Query("SELECT u FROM application_user u WHERE u.username LIKE %:searchText% OR u.firstName LIKE %:searchText% OR u.lastName LIKE %:searchText%")
    Page<ApplicationUser> findUsers(@Param("searchText") String searchText, Pageable pageable);

    @Query("SELECT u FROM application_user u WHERE u.username LIKE %:searchText% OR u.firstName LIKE %:searchText% OR u.lastName LIKE %:searchText%")
    long countUsers(@Param("searchText") String searchText);


}
