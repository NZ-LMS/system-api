package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.dto.response.ResponseCourseThumbnailDTO;
import com.nozomi.system_api.entity.Course;
import com.nozomi.system_api.entity.CourseThumbnail;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.CourseRepository;
import com.nozomi.system_api.repository.CourseThumbnailRepository;
import com.nozomi.system_api.service.CourseThumbnailService;
import com.nozomi.system_api.util.FileDataHandler;
import com.nozomi.system_api.util.UploadedResourceBinaryDataDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseThumbnailServiceImpl implements CourseThumbnailService {

    private final CourseThumbnailRepository courseThumbnailRepository;
    private final CourseRepository courseRepository;
    private final FileServiceImpl fileService;
    private final FileDataHandler fileDataHandler;

    @Value("${aws.bucketName}")
    private String bucket;


    @Override
    public void create(MultipartFile file, String courseId) {
        if (file.isEmpty()) throw new EntryNotFoundException("File is empty");
        Course selectedCourse = courseRepository.findById(courseId).orElseThrow(() -> new EntryNotFoundException(String.format("Course %s not found", courseId)));

        UploadedResourceBinaryDataDTO uploadedResourceBinaryDataDTO = fileService.create(file, bucket, "courses/thumbnails");

        CourseThumbnail.builder()
                .propertyId(UUID.randomUUID().toString())
                .createdDate(new Date())
                .course(selectedCourse)
                .hash(fileDataHandler.blobToByteArray(uploadedResourceBinaryDataDTO.getHash()))
                .directory(uploadedResourceBinaryDataDTO.getDirectory().getBytes())
                .fileName(fileDataHandler.blobToByteArray(uploadedResourceBinaryDataDTO.getFilename()))
                .resourceUrl(fileDataHandler.blobToByteArray(uploadedResourceBinaryDataDTO.getResourceUrl()))
                .build();
    }

    @Override
    public void delete(String courseId) {}

    @Override
    public ResponseCourseThumbnailDTO findByCourseId(String courseId) {return null;}
}
