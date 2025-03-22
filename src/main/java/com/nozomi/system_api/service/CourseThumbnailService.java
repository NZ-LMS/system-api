package com.nozomi.system_api.service;

import com.nozomi.system_api.dto.response.ResponseCourseThumbnailDTO;
import com.nozomi.system_api.entity.Course;
import org.springframework.web.multipart.MultipartFile;

public interface CourseThumbnailService {

    public void create(MultipartFile file, String courseId);
    public void delete(String courseId);
    public ResponseCourseThumbnailDTO findByCourseId(String courseId);

}
