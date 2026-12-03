package com.jobshop.platform.file.scheduler;

import com.jobshop.platform.file.api.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class FileEntityIdCleanupScheduler {

    private final FileService fileService;

    @Scheduled(fixedRateString = "#{${com.jobshop.platform.file.file-cleanup-scheduler-interval-in-min:15} * 60 * 1000}")
    @Transactional
    public void cleanupOrphanedFiles() {
        fileService.cleanUpOrphanFiles();
    }
}
