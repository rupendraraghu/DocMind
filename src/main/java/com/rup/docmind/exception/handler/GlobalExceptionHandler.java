package com.rup.docmind.exception.handler;

import com.rup.docmind.dto.ApiResponse;
import com.rup.docmind.exception.DocumentNotFoundException;
import com.rup.docmind.exception.DocumentProcessingException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DocumentNotFoundException.class)
    public ResponseEntity<?> handleDocumentNotFoundException(DocumentNotFoundException documentNotFoundException) {
        log.warn("Document not found : {}", documentNotFoundException.getMessage(), documentNotFoundException);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.builder().success(false).message(documentNotFoundException.getMessage()).data(null).timestamp(LocalDateTime.now()).build());
    }

    @ExceptionHandler(DocumentProcessingException.class)
    public ResponseEntity<ApiResponse<Object>> handleDocumentProcessingException(DocumentProcessingException documentProcessingException) {
        log.error("Document processing error: {}", documentProcessingException.getMessage(), documentProcessingException);
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(ApiResponse.builder().success(false).message("Failed to process document: " + documentProcessingException.getMessage()).timestamp(LocalDateTime.now()).build());
    }

}
