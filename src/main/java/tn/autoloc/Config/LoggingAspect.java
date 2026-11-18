
package tn.autoloc.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    static final String SERVICE_METHODS = "execution(* tn.autoloc.services..*.*(..))";

    @Before(SERVICE_METHODS)
    public void logBefore(JoinPoint joinPoint) {

        String methodName = joinPoint.getSignature().getName();

        Object[] params = joinPoint.getArgs();

        log.info("Before - Methode appelée : {} | Paramètres : {}", methodName, Arrays.deepToString(params));
    }

    @After(SERVICE_METHODS)
    public void logAfter(JoinPoint joinPoint) {
        log.info("After - Methode terminée : {}", joinPoint.getSignature().getName());
    }
}
