package com.nozomi.system_api.util;

import com.nozomi.system_api.config.S3Config;
import com.nozomi.system_api.entity.AssignmentQuestionImage;
import com.nozomi.system_api.service.FileService;
import jakarta.persistence.PostRemove;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;

import java.nio.charset.StandardCharsets;

/**
 * Entity listener that automatically deletes S3 files when an AssignmentQuestionImage
 * entity is removed from the database
 */
public class AssignmentQuestionImageListener {
    private static final Logger logger = LoggerFactory.getLogger(AssignmentQuestionImageListener.class);


    @Value("${aws.bucketName}")
    private String bucket;
    @PostRemove
    public void onPostRemove(AssignmentQuestionImage image) {
        if (image.getFileName() == null || image.getDirectory() == null) {
            logger.warn("Cannot delete S3 file: fileName or directory is null for image with ID: {}", image.getPropertyId());
            return;
        }

        try {
            // Convert byte arrays to strings
            String fileName = new String(image.getFileName(), StandardCharsets.UTF_8);
            String directory = new String(image.getDirectory(), StandardCharsets.UTF_8);

            // Get services from Spring context
            FileService fileService = BeanUtil.getBean(FileService.class);
            S3Config s3Config = BeanUtil.getBean(S3Config.class);

            // Delete the file from S3
            fileService.delete(fileName, bucket, directory);

            logger.info("Successfully deleted S3 file after entity removal: {}/{}", directory, fileName);
        } catch (Exception e) {
            // Log error but don't re-throw (entity is already deleted from DB)
            logger.error("Failed to delete S3 file for image with ID: {}. Error: {}",
                    image.getPropertyId(), e.getMessage(), e);
        }
    }
}
