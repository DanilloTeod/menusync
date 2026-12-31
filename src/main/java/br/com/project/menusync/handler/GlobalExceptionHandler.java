package br.com.project.menusync.handler;

import br.com.project.menusync.exception.ConflictException;
import br.com.project.menusync.exception.ErrorResponse;
import br.com.project.menusync.exception.NotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(NotFoundException ex) {
        ErrorResponse response = ErrorResponse.builder()
                .message(ex.getMessage()).status(HttpStatus.NOT_FOUND.value()).build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> handleConflictException(ConflictException ex) {
        ErrorResponse response = ErrorResponse.builder()
                .message(ex.getMessage()).status(HttpStatus.CONFLICT.value()).build();

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        ErrorResponse response = ErrorResponse.builder()
                .message(ex.getBindingResult().getFieldError().getDefaultMessage()).status(HttpStatus.BAD_REQUEST.value()).build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

}
