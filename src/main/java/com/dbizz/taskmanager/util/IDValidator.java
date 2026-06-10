package com.dbizz.taskmanager.util;

import com.dbizz.taskmanager.exception.ValidationException;
import jakarta.validation.ConstraintViolationException;

public class IDValidator {

    public static boolean validate(Long id)  {
        if(id==null)
            return false;
        return id >= 1;
    }
}
