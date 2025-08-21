package net.interviewcodingchallenge.zipcodesserver.validation;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;


@Target({ FIELD })
@Retention(RUNTIME)
@Constraint(validatedBy = RestrictionCodeValidator.class)
@Documented
public @interface RestrictionCode  {

    String message() default "Invalid value";

	Class<?>[] groups() default { };

	Class<? extends Payload>[] payload() default { };


}
