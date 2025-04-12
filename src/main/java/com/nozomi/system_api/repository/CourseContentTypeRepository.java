package com.nozomi.system_api.repository;

import com.nozomi.system_api.entity.CourseContentType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseContentTypeRepository extends JpaRepository<CourseContentType, String> {
}
