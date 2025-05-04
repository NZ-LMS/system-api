package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.SuccessStory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SuccessStoryRepository extends JpaRepository<SuccessStory, String> {

    Optional<SuccessStory> findByApplicationUser_UserId(String userId);

    @Query(
            """
            SELECT s FROM SuccessStory s 
            WHERE LOWER(s.applicationUser.username) LIKE LOWER(CONCAT('%', :searchText, '%')) 
            OR LOWER(s.applicationUser.fullName) LIKE LOWER(CONCAT('%', :searchText, '%'))
            """
    )
    Page<SuccessStory> search(@Param("searchText") String searchText, Pageable pageable);
}
