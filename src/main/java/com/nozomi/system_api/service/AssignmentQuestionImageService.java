package com.nozomi.system_api.service;


import org.springframework.web.multipart.MultipartFile;

public interface AssignmentQuestionImageService {
    void uploadImage(MultipartFile image,String questionId);
}
