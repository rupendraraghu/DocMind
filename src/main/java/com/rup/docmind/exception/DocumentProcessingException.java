package com.rup.docmind.exception;

public class DocumentProcessingException extends RuntimeException {

    public DocumentProcessingException() {
        super("Error in Document Processing");
    }

    public DocumentProcessingException(String message) {
        super(message);
    }

    public DocumentProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
