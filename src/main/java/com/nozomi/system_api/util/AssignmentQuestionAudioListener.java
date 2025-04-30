package com.nozomi.system_api.util;

import com.nozomi.system_api.config.S3Config;
import com.nozomi.system_api.entity.AssignmentQuestionRecording;
import com.nozomi.system_api.service.FileService;
import jakarta.persistence.PostRemove;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;

import java.nio.charset.StandardCharsets;

public class AssignmentQuestionAudioListener {
    private static final Logger logger = LoggerFactory.getLogger(AssignmentQuestionAudioListener.class);

    @Value("${aws.bucketName}")
    private String bucket;
    @PostRemove
    public void onPostRemove(AssignmentQuestionRecording audio) {
        if (audio.getFileName() == null || audio.getDirectory() == null) {
            logger.warn("Cannot delete S3 file: fileName or directory is null for audio with ID: {}", audio.getPropertyId());
            return;
        }

        try {
            // Convert byte arrays to strings
            String fileName = new String(audio.getFileName(), StandardCharsets.UTF_8);
            String directory = new String(audio.getDirectory(), StandardCharsets.UTF_8);

            // Get services from Spring context
            FileService fileService = BeanUtil.getBean(FileService.class);
            S3Config s3Config = BeanUtil.getBean(S3Config.class);

            // Delete the file from S3
            fileService.delete(fileName, bucket, directory);

            logger.info("Successfully deleted S3 file after entity removal: {}/{}", directory, fileName);
        } catch (Exception e) {
            // Log error but don't re-throw (entity is already deleted from DB)
            logger.error("Failed to delete S3 file for audio with ID: {}. Error: {}",
                    audio.getPropertyId(), e.getMessage(), e);
        }
    }
}
