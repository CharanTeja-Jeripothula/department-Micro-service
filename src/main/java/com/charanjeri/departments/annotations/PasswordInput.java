package com.charanjeri.departments.annotations;

import com.charanjeri.departments.annotations.validators.PasswordInputValidator;
import com.charanjeri.departments.annotations.validators.PrimeNumberValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {PasswordInputValidator.class})
public @interface PasswordInput {
    String message() default "The password should contain a UPPERCASE letter, a lowercase letter, a digit, a special character, and be at least 10 characters long.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
