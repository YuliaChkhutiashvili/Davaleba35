package com.example.demo.aspect;

import com.example.demo.Aspect;
import com.example.demo.annotation.LogExecutionTime;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log = LogManager.getLogger(LoggingAspect.class);

    @Around("@annotation(logExecutionTime)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint,
                                   LogExecutionTime logExecutionTime) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed(); // უშვებს თვითონ მეთოდს

        long executionTime = System.currentTimeMillis() - start;
        log.info(new StringBuilder().append("⚡ ").append(joinPoint.getSignature()).append(" executed in ").append(executionTime).append("ms").toString());

        return result;
    }
}
