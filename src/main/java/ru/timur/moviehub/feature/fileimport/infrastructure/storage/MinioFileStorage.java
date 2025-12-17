package ru.timur.moviehub.feature.fileimport.infrastructure.storage;

import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.timur.moviehub.shared.storage.FileStorage;

import java.io.ByteArrayInputStream;

@Component
@RequiredArgsConstructor
public class MinioFileStorage implements FileStorage {

    private final StorageConfig storageConfig;
    private final MinioClient minioClient;

    @Override
    public void save(String objectKey, byte[] content) throws Exception {
        minioClient.putObject(
                PutObjectArgs.builder()
                        .bucket(storageConfig.getImportsBucket())
                        .object(objectKey)
                        .stream(new ByteArrayInputStream(content), -1, 10 * 1024 * 1024)
                        .contentType("application/octet-stream")
                        .build()
        );
    }

    @Override
    public byte[] get(String objectKey) throws Exception {
        return minioClient.getObject(
                GetObjectArgs.builder()
                        .bucket(storageConfig.getImportsBucket())
                        .object(objectKey)
                        .build()
        ).readAllBytes();
    }

    @Override
    public void delete(String objectKey) throws Exception {
        minioClient.removeObject(
                RemoveObjectArgs.builder()
                        .bucket(storageConfig.getImportsBucket())
                        .object(objectKey)
                        .build()
        );
    }
}
