package com.gmelo.qrcode.generator.infrastructure;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;

import org.springframework.stereotype.Component;

import com.gmelo.qrcode.generator.ports.StoragePort;

@Component
public class MinIOStorageAdapter implements StoragePort {

    private final MinioClient minioClient;
    private final MinioProperties minioProperties;

    public MinIOStorageAdapter(MinioClient minioClient, MinioProperties minioProperties) {
        this.minioClient = minioClient;
        this.minioProperties = minioProperties;
    }

    @Override
    public String uploadFile(byte[] fileData, String fileName, String contentType) {
        InputStream inputStream = new ByteArrayInputStream(fileData);

        try {
            boolean found = minioClient
                    .bucketExists(BucketExistsArgs.builder().bucket(minioProperties.getBucketName()).build());
            if (!found) {
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(minioProperties.getBucketName()).build());
            }

            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(minioProperties.getBucketName())
                            .object(fileName)
                            .stream(inputStream, fileData.length, -1)
                            .contentType(contentType)
                            .build());

            return String.format("http://localhost:9000/%s/%s", minioProperties.getBucketName(), fileName);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error uploading file", e);
        }
    }
}