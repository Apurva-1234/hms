package com.learning.emp_mgm.Exception;

import java.util.Map;

public class DuplicateFieldException extends RuntimeException {

    private final Map<String, String> fieldErrors;

    public DuplicateFieldException(Map<String, String> fieldErrors) {
        super("Duplicate field values");
        this.fieldErrors = fieldErrors;
    }

    public Map<String, String> getFieldErrors() {
        return fieldErrors;
    }
}
