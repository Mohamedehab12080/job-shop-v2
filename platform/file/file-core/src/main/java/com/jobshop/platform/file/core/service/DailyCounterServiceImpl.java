package com.jobshop.platform.file.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.file.api.repository.DailyCounterRepository;
import com.jobshop.platform.file.api.service.DailyCounterService;
import com.jobshop.platform.file.model.entity.FlDailyCounter;
import com.jobshop.platform.file.model.enums.FileErrors;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
@LogClass
public class DailyCounterServiceImpl implements DailyCounterService {

    public static final Integer COUNTER_ID = 1;
    private static final int MAX_DAILY_COUNT = 99_999;

    private final AtomicInteger counter = new AtomicInteger(0);
    private final DailyCounterRepository dailyCounterRepository;
    private FlDailyCounter flDailyCounter;
    private volatile LocalDate activeDate;

    @PostConstruct
    protected void initializeCounter() {
        FlDailyCounter existing = dailyCounterRepository.selectById(COUNTER_ID)
                .orElseThrow(() -> new BusinessException(FileErrors.COUNTER_NOT_FOUND, COUNTER_ID));

        LocalDate today = LocalDate.now();
        this.flDailyCounter = existing;
        this.activeDate = today;

        if (existing.getLastModification() == null
                || existing.getLastModification().getLastModifiedOn() == null
                || existing.getLastModification().getLastModifiedOn().toLocalDate().isBefore(today)) {
            existing.setCount(0);
            dailyCounterRepository.update(existing);
            counter.set(0);
        } else {
            counter.set(existing.getCount() != null ? existing.getCount() : 0);
        }
    }

    @Override
    @Transactional
    public synchronized int getNewCount() {
        LocalDate today = LocalDate.now();
        if (activeDate == null || activeDate.isBefore(today)) {
            counter.set(0);
            activeDate = today;
        }
        int newValue = counter.incrementAndGet();
        if (newValue > MAX_DAILY_COUNT) {
            throw new IllegalStateException("Daily FID counter limit reached: " + MAX_DAILY_COUNT);
        }
        FlDailyCounter entity = dailyCounterRepository.selectById(COUNTER_ID)
                .orElse(this.flDailyCounter);
        entity.setCount(newValue);
        this.flDailyCounter = dailyCounterRepository.update(entity);
        return newValue;
    }

    @Override
    @Transactional
    public synchronized void resetCounter() {
        counter.set(0);
        activeDate = LocalDate.now();
        FlDailyCounter entity = dailyCounterRepository.selectById(COUNTER_ID)
                .orElse(this.flDailyCounter);
        entity.setCount(0);
        this.flDailyCounter = dailyCounterRepository.update(entity);
    }
}
