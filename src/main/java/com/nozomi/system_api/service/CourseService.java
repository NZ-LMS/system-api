package com.nozomi.system_api.service;


import com.nozomi.system_api.dto.request.RequestCourseDTO;
import com.nozomi.system_api.dto.response.ResponseCourseDTO;
import com.nozomi.system_api.dto.response.paginate.CoursePaginateDTO;

public interface CourseService {

    public void create(RequestCourseDTO requestCourseDTO);
    public void update(RequestCourseDTO requestCourseDTO);
    public void delete(String courseId);
    public void changeStatus(String courseId, Boolean status);

    public ResponseCourseDTO findById(String courseId);
    public CoursePaginateDTO findAll(String searchText, int pageNo, int pageSize);
}
