
package com.deloitte.taskapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

@ExceptionHandler(TaskNotFoundException.class)
public ResponseEntity<?> handleTaskNotFound(TaskNotFoundException ex){

Map<String,String> error=new HashMap<>();
error.put("error",ex.getMessage());

return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
}

@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex){

Map<String,String> errors=new HashMap<>();

ex.getBindingResult().getFieldErrors()
.forEach(e -> errors.put(e.getField(),e.getDefaultMessage()));

return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
}

}
