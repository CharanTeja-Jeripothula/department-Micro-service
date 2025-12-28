package com.charanjeri.departments.annotations;

import com.charanjeri.departments.annotations.validators.PrimeNumberValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jdk.jfr.Category;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(
        validatedBy = {PrimeNumberValidator.class}
)
public @interface PrimeNumberInput {
    String message() default "The number must be a prime number.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
