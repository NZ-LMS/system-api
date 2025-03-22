package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.request.RequestCourseDTO;
import com.nozomi.system_api.dto.response.ResponseCourseDTO;
import com.nozomi.system_api.dto.response.paginate.CoursePaginateDTO;
import com.nozomi.system_api.entity.Course;
import com.nozomi.system_api.entity.CourseThumbnail;
import com.nozomi.system_api.exception.InternalServerErrorException;
import com.nozomi.system_api.repository.CourseRepository;
import com.nozomi.system_api.service.CourseService;
import com.nozomi.system_api.service.FileService;
import com.nozomi.system_api.util.FileDataHandler;
import com.nozomi.system_api.util.UploadedResourceBinaryDataDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final FileService fileService;
    private final FileDataHandler fileDataHandler;

    @Value("${aws.bucketName}")
    private String bucket;


    @Override
    public void create(RequestCourseDTO requestCourseDTO) {
        Course course = createCourse(requestCourseDTO);

        UploadedResourceBinaryDataDTO uploadedResourceBinaryDataDTO = fileService.create(requestCourseDTO.getCourseThumbnail(), bucket, "courses/thumbnails");
        CourseThumbnail courseThumbnail = null;
        try {
            courseThumbnail = CourseThumbnail.builder()
                    .propertyId(UUID.randomUUID().toString())
                    .createdDate(new SimpleDateFormat("yyyy-MM-dd").parse(requestCourseDTO.getCreatedDate()))
                    .course(course)
                    .hash(fileDataHandler.blobToByteArray(uploadedResourceBinaryDataDTO.getHash()))
                    .directory(uploadedResourceBinaryDataDTO.getDirectory().getBytes())
                    .fileName(fileDataHandler.blobToByteArray(uploadedResourceBinaryDataDTO.getFilename()))
                    .resourceUrl(fileDataHandler.blobToByteArray(uploadedResourceBinaryDataDTO.getResourceUrl()))
                    .build();
        } catch (ParseException e) {
            throw new InternalServerErrorException("Error while converting date: "+e.getMessage());
        }

        course.setCourseThumbnail(courseThumbnail);

        courseRepository.save(course);

    }

    @Override
    public void update(RequestCourseDTO requestCourseDTO) {

    }

    @Override
    public void delete(String courseId) {

    }

    @Override
    public void changeStatus(String courseId, Boolean status) {

    }

    @Override
    public ResponseCourseDTO findById(String courseId) {
        return null;
    }

    @Override
    public CoursePaginateDTO findAll(String searchText, int pageNo, int pageSize) {
        return null;
    }

    private Course createCourse(RequestCourseDTO dto) {
        try {
            return Course.builder()
                    .propertyId(UUID.randomUUID().toString())
                    .name(dto.getName())
                    .description(dto.getDescription())
                    .duration(dto.getDuration())
                    .price(dto.getPrice())
                    .activeStatus(true)
                    .introVideoUrl(dto.getIntroVideoUrl())
                    .createdAt(new SimpleDateFormat("yyyy-MM-dd").parse(dto.getCreatedDate()))
                    .updatedAt(null)
                    .courseLevel(dto.getCourseLevel())
                    .build();
        } catch (ParseException e) {
            throw new InternalServerErrorException("Error while converting date: "+e.getMessage());
        }
    }
}
