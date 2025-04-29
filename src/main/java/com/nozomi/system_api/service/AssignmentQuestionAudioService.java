package com.nozomi.system_api.service;

import org.springframework.web.multipart.MultipartFile;

public interface AssignmentQuestionAudioService {
    void uploadImage(MultipartFile audio,String questionId);
}
