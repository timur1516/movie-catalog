package ru.timur.moviehub.feature.fileimport.infrastructure.storage;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "storage")
public class StorageConfig {

    private String importsBucket = "imports";
}
