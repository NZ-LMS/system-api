package com.nozomi.system_api.advisers;

import com.nozomi.system_api.exception.*;
import com.nozomi.system_api.util.StandardResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppWideExceptionHandler {

    @ExceptionHandler(EntryNotFoundException.class)
    public ResponseEntity<StandardResponseDTO> handleEntryNorFoundException(EntryNotFoundException exception) {
        return new ResponseEntity<>(
               new StandardResponseDTO(404, exception.getMessage(), exception),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(DuplicateEntryException.class)
    public ResponseEntity<StandardResponseDTO> handleDuplicateEntryException(DuplicateEntryException exception) {
        return new ResponseEntity<>(
                new StandardResponseDTO(409, exception.getMessage(), exception),
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<StandardResponseDTO> handleBadRequestException(BadRequestException exception) {
        return new ResponseEntity<>(
                new StandardResponseDTO(400, exception.getMessage(), exception),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<StandardResponseDTO> handleUnauthorizedException(UnauthorizedException exception) {
        return new ResponseEntity<>(
                new StandardResponseDTO(401, exception.getMessage(), exception),
                HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(EmailServiceException.class)
    public ResponseEntity<StandardResponseDTO> handleEmailServiceException(EmailServiceException exception) {
        return new ResponseEntity<>(
                new StandardResponseDTO(500, exception.getMessage(), exception),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @ExceptionHandler(AmazonS3ServiceException.class)
    public ResponseEntity<StandardResponseDTO> handleAmazonS3ServiceException(AmazonS3ServiceException exception) {
        return new ResponseEntity<>(
                new StandardResponseDTO(500, exception.getMessage(), exception),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @ExceptionHandler(InternalServerErrorException.class)
    public ResponseEntity<StandardResponseDTO> handleInternalServerErrorException(InternalServerErrorException exception) {
        return new ResponseEntity<>(
                new StandardResponseDTO(500, exception.getMessage(), exception),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }


}
