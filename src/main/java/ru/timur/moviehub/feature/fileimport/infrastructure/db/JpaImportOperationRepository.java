package ru.timur.moviehub.feature.fileimport.infrastructure.db;

import org.springframework.stereotype.Repository;
import ru.timur.moviehub.feature.fileimport.domain.ImportOperation;
import ru.timur.moviehub.feature.fileimport.domain.ImportOperationRepository;
import ru.timur.moviehub.platform.db.jpa.JpaPagingAndSortingRepository;

@Repository
public class JpaImportOperationRepository
        extends JpaPagingAndSortingRepository<ImportOperation, Long>
        implements ImportOperationRepository {
    public JpaImportOperationRepository() {
        super(ImportOperation.class);
    }
}
