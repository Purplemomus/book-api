package com.example.book_api;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;

@RestController

@RequestMapping("/books")

public class BookController {

    private final BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@Valid @RequestBody Book book){

        bookService.addBook(book);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(book);
    }



    @PutMapping ("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable int id,
            @RequestBody Book updatedBook){
        Book book = bookService.updateBook (id, updatedBook);
        return ResponseEntity.ok(book);

    }

    @PatchMapping("/{id}")
    public ResponseEntity <Book> updateBookPartially(
        @PathVariable int id,
        @RequestBody Book updatedBook){
        
    Book book = bookService.updatedBookPartially(id,updatedBook);
    if ( book == null ){
        throw new BookNotFoundException(id);
    }
    return ResponseEntity.ok(book);

        }


    @DeleteMapping("/{id}")
    public ResponseEntity <Book> deleteBook(@PathVariable int id){

        Book book = bookService.deleteBook(id);

        return ResponseEntity.ok(book);
    }
    

    @GetMapping
    public List<Book> getBooks(){
        return bookService.getBooks();
    }

    @GetMapping ("/{id}")
    public ResponseEntity<Book> getBookById (@PathVariable int id){

        Book book = bookService.getBookById(id);

        return ResponseEntity.ok(book);
    }



}
