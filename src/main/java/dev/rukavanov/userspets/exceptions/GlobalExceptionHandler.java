package dev.rukavanov.userspets.exceptions;

import jakarta.validation.UnexpectedTypeException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ServerMessageError> handleValidation(
            MethodArgumentNotValidException ex
    ) {
        log.info(ex.getMessage(), ex);
        var error = new ServerMessageError(
                "Bad Request", "Проверьте поля запроса", LocalDateTime.now());
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(NoSuchElementException.class)

    public ResponseEntity<ServerMessageError> handleNotFound(
            NoSuchElementException ex
    ) {
        log.info(ex.getMessage(), ex);
        var error = new ServerMessageError(
                "Not Found", ex.getMessage(), LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(UnexpectedTypeException.class)
    public ResponseEntity<ServerMessageError> handleBadRequest(
            UnexpectedTypeException ex
    ) {
        log.info(ex.getMessage(), ex);
        var error = new ServerMessageError("Internal error  ",
                ex.getMessage(), LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

}
