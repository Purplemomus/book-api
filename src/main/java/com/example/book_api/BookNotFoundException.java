package com.example.book_api;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(int id){
        super("Book not found with id: " + id);
    }
    
}
