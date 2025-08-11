package com.gmelo.qrcode.generator.infrastructure;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.gmelo.qrcode.generator.ports.StoragePort;

@Component
public class MinIOStorageAdapter implements StoragePort {

    private final MinioClient minioClient;
    private final String bucketName;

    public MinIOStorageAdapter(
            MinioClient minioClient,
            @Value("${minio.bucket-name}") String bucketName) {
        this.minioClient = minioClient;
        this.bucketName = bucketName;
    }

    @Override
    public String uploadFile(byte[] fileData, String fileName, String contentType) {
        InputStream inputStream = new ByteArrayInputStream(fileData);

        try {
            boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (!found) {
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
            }

            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(fileName)
                            .stream(inputStream, fileData.length, -1)
                            .contentType(contentType)
                            .build());

            return String.format("http://localhost:9000/%s/%s", bucketName, fileName);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error uploading file", e);
        }
    }
}