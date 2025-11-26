package com.prachi.organizer.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;

import java.util.stream.Collectors;
@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<Object>
handleValidation(MethodArgumentNotValidException ex) {
Map<String, String> errors =
ex.getBindingResult().getFieldErrors().stream()
.collect(Collectors.toMap(FieldError::getField,
FieldError::getDefaultMessage));
return new ResponseEntity<>(Map.of("errors", errors), new
HttpHeaders(), HttpStatus.BAD_REQUEST);
}
@ExceptionHandler(ConflictException.class)
public ResponseEntity<Object> handleConflict(ConflictException ex) {
return
ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message",
ex.getMessage()));
}
@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<Object> handleNotFound(ResourceNotFoundException ex) {
return
ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message",
ex.getMessage()));
}
@ExceptionHandler(Exception.class)
public ResponseEntity<Object> handleAll(Exception ex) {
ex.printStackTrace();
return
ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message",
"Internal error"));
}
}
