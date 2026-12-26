package com.example.book_system.aop.logging;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class ServiceLoggingAspect {

    @Pointcut("within(com.example.book_system.service..*)")
    public void servicePointcut() {
    }

    @Around("servicePointcut()")
    public Object logMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        String method = joinPoint.getSignature().toShortString();

        log.info("-> {} args: {}", method, formatArgs(joinPoint));

        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            log.info("<- {} in {} ms", method, System.currentTimeMillis() - start);
            return result;
        } catch (Throwable ex) {
            log.error("!! {} args:[{}] failed in {} ms", method, formatArgs(joinPoint), System.currentTimeMillis() - start, ex);
            throw ex;
        }
    }

    private String formatArgs(ProceedingJoinPoint joinPoint) {
        MethodSignature sig = (MethodSignature) joinPoint.getSignature();
        String[] names = sig.getParameterNames();
        Object[] args = joinPoint.getArgs();
        if (args == null || args.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.length; i++) {
            if (i > 0) sb.append(", ");
            String name = (names != null && i < names.length) ? names[i] : "arg" + i;
            sb.append(name).append('=').append(args[i]);
        }
        return sb.toString();
    }
}
