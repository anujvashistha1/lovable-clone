package com.codingshuttle.projects.lovable_clone.error;


import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionalHandler extends RuntimeException{

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> handleBadRequest (BadRequestException ex)
    {
        ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST,
                ex.getMessage());
        log.error(apiError.toString(),ex);
        return ResponseEntity.status(apiError.status()).body(apiError);
    }

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ApiError> handleResourceNotFound (ResourceNotFound ex)
    {
        ApiError apiError = new ApiError(HttpStatus.NOT_FOUND,
                ex.getResourceName()+" with id "+ex.getResourceId()+" missing");
        log.error(apiError.toString(),ex);
        return ResponseEntity.status(apiError.status()).body(apiError);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex)
    {

      List<ApiFieldError> error =  ex.getBindingResult()
              .getFieldErrors()
              .stream()
              .map(errors ->new ApiFieldError(
                      errors.getField(),
                      errors.getDefaultMessage()
              ))
              .toList();


        ApiError apiError = new ApiError(
                HttpStatus.BAD_REQUEST,
                "Input validation failed ",
                error );
        log.error(apiError.toString(),ex);
        return ResponseEntity.status(apiError.status()).body(apiError);
    }
}
