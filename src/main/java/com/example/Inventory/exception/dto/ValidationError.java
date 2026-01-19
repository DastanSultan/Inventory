package com.example.Inventory.exception.dto;

import java.util.ArrayList;
import java.util.List;

public class ValidationError{
    private int status;
    private List<FieldError> errorResponses = new ArrayList<>();

    public ValidationError(int status, List<FieldError> errorResponses){
        this.status = status;
        this.errorResponses = errorResponses;
    }

    public int getStatus( ){
        return status;
    }

    public List<FieldError> getErrorResponses( ){
        return errorResponses;
    }
}
