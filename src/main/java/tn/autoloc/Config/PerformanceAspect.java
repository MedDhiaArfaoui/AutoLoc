package tn.autoloc.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    private static final int SLOW_THRESHOLD_MS = 1000;

    @Around(LoggingAspect.SERVICE_METHODS)
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.nanoTime();
        try {
            return joinPoint.proceed();
        } finally {
            double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
            String methodName = joinPoint.getSignature().getName();
            log.info("Around - {} exécutée en {} ms", methodName, elapsedMs);
            if (elapsedMs > SLOW_THRESHOLD_MS) {
                log.warn("Around - {} dépasse {} ms ({} ms)", methodName, SLOW_THRESHOLD_MS, elapsedMs);
            }
        }
    }
}
