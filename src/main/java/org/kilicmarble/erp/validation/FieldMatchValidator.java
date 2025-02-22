package org.kilicmarble.erp.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.kilicmarble.erp.web.rest.errors.ErrorConstants;
import org.kilicmarble.erp.web.rest.errors.PasswordDoesnotMatchException;

import java.lang.reflect.Field;

public class FieldMatchValidator implements ConstraintValidator<FieldMatch, Object> {
    private String firstField;
    private String secondField;

    @Override
    public void initialize(FieldMatch constraintAnnotation) {
        this.firstField = constraintAnnotation.first();
        this.secondField = constraintAnnotation.second();
    }

    @Override
    public boolean isValid(Object o, ConstraintValidatorContext constraintValidatorContext) {

        try{
            Field firstField = o.getClass().getDeclaredField(this.firstField);
            Field secondField = o.getClass().getDeclaredField(this.secondField);
            firstField.setAccessible(true);
            secondField.setAccessible(true);

            Object firstFieldValue = firstField.get(o);
            Object secondFieldValue = secondField.get(o);
            if(!firstFieldValue.equals(secondFieldValue)){
                throw new PasswordDoesnotMatchException();
            }
            return true;
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
