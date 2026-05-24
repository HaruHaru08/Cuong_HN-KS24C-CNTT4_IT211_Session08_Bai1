package com.example.it211_session08_bai01.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* com.example.it211_session08_bai01.service.*.inspectInventory(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        long duration = end - start;
        System.out.println(">>> [PERFORMANCE] " + joinPoint.getSignature().getName()
                + " executed in " + duration + " ms");
        return result;
    }
}