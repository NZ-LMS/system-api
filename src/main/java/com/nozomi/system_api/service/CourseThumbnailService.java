package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.response.ResponseCourseThumbnailDTO;
import com.nozomi.system_api.entity.Course;
import org.springframework.web.multipart.MultipartFile;

public interface CourseThumbnailService {

     void create(MultipartFile file, String courseId);
     void delete(String courseId);
     ResponseCourseThumbnailDTO findByCourseId(String courseId);

     void update(MultipartFile file, String courseId);
}
