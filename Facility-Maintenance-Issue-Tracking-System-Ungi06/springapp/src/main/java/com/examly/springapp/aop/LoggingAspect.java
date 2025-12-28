package com.examly.springapp.aop;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @After("execution(* com.examly.springapp..*(..))")
    public void log() {
        System.out.println("Method executed");
    }
}
