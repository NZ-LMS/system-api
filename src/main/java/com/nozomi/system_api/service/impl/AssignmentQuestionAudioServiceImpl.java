package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.entity.AssignmentQuestion;
import com.nozomi.system_api.entity.AssignmentQuestionImage;
import com.nozomi.system_api.entity.AssignmentQuestionRecording;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.AssignmentQuestionAudioRepository;
import com.nozomi.system_api.repository.AssignmentQuestionImageRepository;
import com.nozomi.system_api.repository.AssignmentQuestionRepository;
import com.nozomi.system_api.service.AssignmentQuestionAudioService;
import com.nozomi.system_api.util.FileDataHandler;
import com.nozomi.system_api.util.UploadedResourceBinaryDataDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AssignmentQuestionAudioServiceImpl implements AssignmentQuestionAudioService {
    private final AssignmentQuestionImageRepository assignmentQuestionImageRepository;
    private final AssignmentQuestionAudioRepository assignmentQuestionAudioRepository;
    private final AssignmentQuestionRepository assignmentQuestionRepository;
    private final FileServiceImpl fileService;
    private final FileDataHandler fileDataHandler;

    @Value("${aws.bucketName}")
    private String bucket;

    @Override
    public void uploadImage(MultipartFile audio,String questionId) {
        if ((audio == null || audio.isEmpty()) && (audio == null)) {
            throw new EntryNotFoundException("Image must be provided");
        }

        Optional<AssignmentQuestion> selectedQuestion = assignmentQuestionRepository.findById(questionId);
        if (selectedQuestion.isEmpty()) throw new EntryNotFoundException("Question Data Not Found");

        AssignmentQuestionRecording assignmentQuestionRecording = null;

        if (!audio.isEmpty()) {
            UploadedResourceBinaryDataDTO uploadedAudio = fileService.create(audio, bucket, "assignments/question-audios");

            assignmentQuestionRecording = assignmentQuestionAudioRepository.save(
                    AssignmentQuestionRecording.builder()
                            .propertyId(UUID.randomUUID().toString())
                            .createdDate(Instant.now().toString())
                            .hash(fileDataHandler.blobToByteArray(uploadedAudio.getHash()))
                            .directory(uploadedAudio.getDirectory().getBytes())
                            .fileName(fileDataHandler.blobToByteArray(uploadedAudio.getFilename()))
                            .resourceUrl(fileDataHandler.blobToByteArray(uploadedAudio.getResourceUrl()))
                            .build()
            );
        }
        AssignmentQuestion finalQuestion = selectedQuestion.get();
        finalQuestion.setAssignmentQuestionRecording(assignmentQuestionRecording);

        assignmentQuestionRepository.save(finalQuestion);

    }
}
