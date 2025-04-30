package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.entity.AssignmentQuestion;
import com.nozomi.system_api.entity.AssignmentQuestionImage;
import com.nozomi.system_api.entity.AssignmentQuestionRecording;
import com.nozomi.system_api.exception.EntryNotFoundException;
import com.nozomi.system_api.repository.AssignmentQuestionAudioRepository;
import com.nozomi.system_api.repository.AssignmentQuestionImageRepository;
import com.nozomi.system_api.repository.AssignmentQuestionRepository;
import com.nozomi.system_api.service.AssignmentQuestionImageService;
import com.nozomi.system_api.util.FileDataHandler;
import com.nozomi.system_api.util.UploadedResourceBinaryDataDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.sql.SQLException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AssignmentQuestionImageServiceImpl implements AssignmentQuestionImageService {
    private final AssignmentQuestionImageRepository assignmentQuestionImageRepository;
    private final AssignmentQuestionRepository assignmentQuestionRepository;
    private final FileServiceImpl fileService;
    private final FileDataHandler fileDataHandler;

    @Value("${aws.bucketName}")
    private String bucket;
    @Override
    public void uploadImage(MultipartFile image, String questionId) {

        if ((image == null || image.isEmpty()) && (image == null)) {
            throw new EntryNotFoundException("Image must be provided");
        }

        Optional<AssignmentQuestion> selectedQuestion = assignmentQuestionRepository.findById(questionId);
        if (selectedQuestion.isEmpty()) throw new EntryNotFoundException("Question Not Found");

        AssignmentQuestionImage assignmentQuestionImage = null;

        if (!image.isEmpty()) {
            UploadedResourceBinaryDataDTO uploadedImage = fileService.create(image, bucket, "assignments/question-images");

            assignmentQuestionImage = assignmentQuestionImageRepository.save(
                    AssignmentQuestionImage.builder()
                            .propertyId(UUID.randomUUID().toString())
                            .createdDate(Instant.now().toString())
                            .hash(fileDataHandler.blobToByteArray(uploadedImage.getHash()))
                            .directory(uploadedImage.getDirectory().getBytes())
                            .fileName(fileDataHandler.blobToByteArray(uploadedImage.getFilename()))
                            .resourceUrl(fileDataHandler.blobToByteArray(uploadedImage.getResourceUrl()))
                            .build()
            );
        }

        AssignmentQuestion finalQuestion = selectedQuestion.get();
        finalQuestion.setAssignmentQuestionImage(assignmentQuestionImage);

        assignmentQuestionRepository.save(finalQuestion);
    }

    @Override
    public void updateImage(MultipartFile audio, String imageId) throws SQLException {
        if (audio.isEmpty()) throw new EntryNotFoundException("Image not found");
        if (imageId.isEmpty()) throw new EntryNotFoundException("Image id not found");

        Optional<AssignmentQuestionImage> selectedImageData = assignmentQuestionImageRepository.findById(imageId);
        if (selectedImageData.isEmpty()) throw new EntryNotFoundException("Image data not found and please check your question id");

        fileService.delete(
                fileDataHandler.blobToString(new SerialBlob(selectedImageData.get().getFileName())),
                bucket,
                fileDataHandler.blobToString(new SerialBlob(selectedImageData.get().getDirectory()))
        );
        UploadedResourceBinaryDataDTO uploadedResourceBinaryDataDTO = fileService.create(audio, bucket, "assignments/question-images");

        selectedImageData.get().setCreatedDate(LocalDateTime.now().toString());
        selectedImageData.get().setHash(fileDataHandler.blobToByteArray(uploadedResourceBinaryDataDTO.getHash()));
        selectedImageData.get().setFileName(fileDataHandler.blobToByteArray(uploadedResourceBinaryDataDTO.getFilename()));
        selectedImageData.get().setDirectory(fileDataHandler.blobToByteArray(uploadedResourceBinaryDataDTO.getResourceUrl()));
        selectedImageData.get().setResourceUrl(fileDataHandler.blobToByteArray(uploadedResourceBinaryDataDTO.getResourceUrl()));
    }
}
