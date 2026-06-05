/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gamelog.GameLog.Exception;

import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

/**
 *
 * @author johan
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleResourceNotFoundException(ResourceNotFoundException pEx, WebRequest pWebRequest){
        ErrorDetails lError = new ErrorDetails(LocalDateTime.now(), pEx.getMessage(), pWebRequest.getDescription(false), "NOT FOUND");
        return new ResponseEntity<>(lError,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorDetails> handleInvalidCredentialsException(InvalidCredentialsException pEx, WebRequest pWebRequest) {
        ErrorDetails lError = new ErrorDetails(LocalDateTime.now(), pEx.getMessage(), pWebRequest.getDescription(false), "UNAUTHORIZED");
        return new ResponseEntity<>(lError, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorDetails> handleIllegalArgumentException(IllegalArgumentException pEx, WebRequest pWebRequest) {
        ErrorDetails lError = new ErrorDetails(LocalDateTime.now(), pEx.getMessage(), pWebRequest.getDescription(false), "BAD REQUEST");
        return new ResponseEntity<>(lError, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorDetails> handleAccessDeniedException(AccessDeniedException pEx, WebRequest pWebRequest) {
        ErrorDetails lError = new ErrorDetails(LocalDateTime.now(), pEx.getMessage(), pWebRequest.getDescription(false), "FORBIDDEN");
        return new ResponseEntity<>(lError, HttpStatus.FORBIDDEN);
    }
}
