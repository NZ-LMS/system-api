package com.nozomi.system_api.service;


import com.nozomi.system_api.dto.request.RequestCourseDTO;
import com.nozomi.system_api.dto.response.ResponseCourseDTO;
import com.nozomi.system_api.dto.response.paginate.PaginateCourseDTO;

import java.util.List;

public interface CourseService {

    public void create(RequestCourseDTO requestCourseDTO);
    public void update(RequestCourseDTO requestCourseDTO, String courseId);
    public void delete(String courseId);
    public boolean changeStatus(String courseId);

    int count(String searchText);
    public ResponseCourseDTO findById(String courseId);
    public List<ResponseCourseDTO> findAll(String searchText);
}
