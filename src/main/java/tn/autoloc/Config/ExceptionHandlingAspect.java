package tn.autoloc.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class ExceptionHandlingAspect {

    @AfterThrowing(pointcut = LoggingAspect.SERVICE_METHODS, throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception) {
        log.error("AfterThrowing - Méthode : {} | Type : {} | Message : {}",
                joinPoint.getSignature().getName(), exception.getClass().getName(), exception.getMessage());
    }
}
