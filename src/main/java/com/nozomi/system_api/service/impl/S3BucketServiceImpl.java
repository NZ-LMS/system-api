package com.nozomi.system_api.service.impl;

import com.nozomi.system_api.exception.AmazonS3ServiceException;
import com.nozomi.system_api.service.S3BucketService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

@Service
@RequiredArgsConstructor
public class S3BucketServiceImpl implements S3BucketService {

    private final S3Client s3Client;

    private static final Logger logger = LoggerFactory.getLogger(S3BucketServiceImpl.class);

    @Override
    public void createBucket(String bucketName) {
        if (!doesBucketExist(bucketName)) {
            try {
                CreateBucketRequest bucketRequest = CreateBucketRequest.builder()
                        .bucket(bucketName)
                        .build();

                CreateBucketResponse response = s3Client.createBucket(bucketRequest);
                logger.info("Successfully created S3 bucket: {}., Location: {}", bucketName, response.location());
            } catch (S3Exception e) {
                logger.error("Failed to create S3 bucket. Error: {}", e.awsErrorDetails().errorMessage());
                throw new AmazonS3ServiceException("Failed to Create S3 Bucket");

            }
        }
    }


    public boolean doesBucketExist(String bucketName) {
        HeadBucketResponse headBucketResponse = null;
            try {
                headBucketResponse = s3Client.headBucket(HeadBucketRequest.builder().bucket(bucketName).build());
                return headBucketResponse.sdkHttpResponse().isSuccessful();
            }catch (S3Exception e) {
                if (headBucketResponse != null && headBucketResponse.sdkHttpResponse().statusCode() == 403) throw new AmazonS3ServiceException("Access Denied.Haven't enough permissions to access this bucket.");
                return false;
            }


    }
}
