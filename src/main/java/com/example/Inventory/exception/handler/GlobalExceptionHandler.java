package com.example.Inventory.exception.handler;

import com.example.Inventory.exception.consum.BadRequestException;
import com.example.Inventory.exception.consum.ResourseNotFoundException;
import com.example.Inventory.exception.dto.ErrorResponse;
import com.example.Inventory.exception.dto.FieldError;
import com.example.Inventory.exception.dto.ValidationError;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler( ResourseNotFoundException.class)
    public ResponseEntity<ErrorResponse> responseResponseEntity(ResourseNotFoundException ex,
                                                                HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new com.example.Inventory.exception.dto.ErrorResponse(
                        HttpStatus.NOT_FOUND.value(),
                        HttpStatus.NOT_FOUND.name(),
                        ex.getMessage(),
                        request.getRequestURI()
                )
        );
    }
    @ExceptionHandler( BadRequestException.class)
    public ResponseEntity<ErrorResponse> badResponse(BadRequestException ex,
                                                     HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ErrorResponse(
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.name(),
                        ex.getMessage(),
                        request.getRequestURI()
                )
        );
    }

    @ExceptionHandler( MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationError> validationError(MethodArgumentNotValidException ex,
                                                           HttpServletRequest request){
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(e -> new FieldError(e.getField(), e.getDefaultMessage())).toList();

        ValidationError validationError = new ValidationError(
                HttpStatus.BAD_REQUEST.value(),
                fieldErrors
        );
        return ResponseEntity.badRequest().body(validationError);
    }
}
