package com.jobshop.lib.logger.core.aspect;

import lombok.AllArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.logger.annotation.LogFunction;
import com.jobshop.lib.logger.model.config.AbstractLoggerAdapterConfig;


@Aspect
@Component
@AllArgsConstructor
public class InputOutputLogAspect {
    private final Logger logger = LoggerFactory.getLogger(InputOutputLogAspect.class);
    private final AbstractLoggerAdapterConfig loggerConfig;

    @Around("@within(logClass)")
    public Object logClassOperation(ProceedingJoinPoint pjp, LogClass logClass) throws Throwable {
        return logOperation(pjp);
    }

    @Around("@annotation(logFunction)")
    public Object logFunctionOperation(ProceedingJoinPoint pjp, LogFunction logFunction) throws Throwable {
        return logOperation(pjp);
    }

    private Object logOperation(ProceedingJoinPoint pjp) throws Throwable {
        if (!loggerConfig.getIsFnInputOutputLogEnabled()) {
            return pjp.proceed();
        }

        String className = pjp.getTarget().getClass().getSimpleName();
        String functionName = pjp.getSignature().getName();
        String identifier = className + "." + functionName + "()";

        Object[] args = pjp.getArgs();
        logger.debug("[{}] Starts with Input: \n{} ", identifier, args);

        long startTime = System.nanoTime();
        Object result = pjp.proceed();
        double durationInMs = (System.nanoTime() - startTime) / 1_000_000.0;
        logger.info("[{}] is executed successfully in {} ms", identifier, String.format("%.3f", durationInMs));
//        logger.info("[{}] is executed successfully", identifier);
        logger.debug("[{}] Ends with output \n{} ", identifier, result);

        return result;
    }

}
