package com.example.book_system.exception;

public class BookQuantityReductionException extends RuntimeException {
    public BookQuantityReductionException(String message) {
        super(message);
    }
}
