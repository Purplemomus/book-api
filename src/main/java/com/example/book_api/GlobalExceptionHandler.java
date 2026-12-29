package com.example.book_api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;


@RestControllerAdvice 
public class GlobalExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    @ResponseStatus (HttpStatus.NOT_FOUND)

    public String handleBookNotFound(BookNotFoundException ex){
        return ex.getMessage();
    }


    
    @ExceptionHandler (MethodArgumentNotValidException.class)
    @ResponseStatus (HttpStatus.BAD_REQUEST)

    public String handlerValidationError (MethodArgumentNotValidException ex) {
        return "Invalid Input: " + ex.getBindingResult()
                .getFieldError()
                .getDefaultMessage();
    }
    
}
