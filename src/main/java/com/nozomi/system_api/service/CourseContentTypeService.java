package com.nozomi.system_api.service;


import com.nozomi.system_api.dto.response.ResponseCourseContentTypeDTO;

import java.util.List;

public interface CourseContentTypeService {

    void initializeCourseContentType();
    List<ResponseCourseContentTypeDTO> findAll();


}
