package com.ecommerce.Ecommerce_Project.exceptions;

import com.ecommerce.Ecommerce_Project.payload.ResponseAPI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class MyGlobalExceptionsHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> myMethodArgumentNotValidException(MethodArgumentNotValidException err) {
        Map<String,String> response = new HashMap<>();
        err.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError)error).getField();
            String message = error.getDefaultMessage();
            response.put(fieldName, message);
        });
        return new ResponseEntity<Map<String,String>>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResponseAPI> myResourceNotFoundException(Exception e){
        String message = e.getMessage();
        ResponseAPI responseAPI = new ResponseAPI(message, false);
        return new ResponseEntity<>(responseAPI, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(APIException.class)
    public ResponseEntity<ResponseAPI> myAPIException (Exception e){
        String message = e.getMessage();
        ResponseAPI responseAPI = new ResponseAPI(message, false);
        return new ResponseEntity<>(responseAPI, HttpStatus.BAD_REQUEST);
    }
}