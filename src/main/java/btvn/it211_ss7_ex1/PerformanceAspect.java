package btvn.it211_ss7_ex1;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    /**
     * Pointcut: Bắt tất cả các phương thức (*)
     * thuộc tất cả các class (*)
     * trong package com.bank.digital.transaction.service
     * với bất kỳ tham số nào (..)
     */
    @Around("execution(* btvn.it211_ss7_ex1.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        // 1. Lấy thời gian bắt đầu
        long startTime = System.currentTimeMillis();

        // 2. Cho phép phương thức gốc (target method) thực thi
        Object result = joinPoint.proceed();

        // 3. Lấy thời gian kết thúc và tính toán
        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        // 4. Lấy tên phương thức để log cho rõ ràng
        String methodName = joinPoint.getSignature().getName();

        // 5. In ra log
        System.out.println("LOG (AOP): Phương thức " + methodName + " chạy trong " + executionTime + "ms");

        return result;
    }
}
