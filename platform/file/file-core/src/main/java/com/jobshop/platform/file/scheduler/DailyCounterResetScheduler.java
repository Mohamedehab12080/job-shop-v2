package com.jobshop.platform.file.scheduler;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.file.api.service.DailyCounterService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@LogClass
public class DailyCounterResetScheduler {

    private final DailyCounterService dailyCounterService;

    @Scheduled(cron = "0 0 0 * * ?")
    public void resetCounterAtMidnight() {
        dailyCounterService.resetCounter();
    }
}
