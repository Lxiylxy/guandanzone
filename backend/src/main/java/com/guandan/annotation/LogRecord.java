package com.guandan.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LogRecord {

    String operationType();

    String operationModule();

    String operationDesc();

    String targetType() default "";

    boolean recordParams() default false;
}
