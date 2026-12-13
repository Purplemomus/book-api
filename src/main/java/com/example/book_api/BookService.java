package com.example.book_api;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service 
public class BookService {
    private final BookRepository bookRepository;

    private Book findBookById(int id){
        for (Book book : books){
            if (book.getId() == id){
                return book;
            }
        }
        return null;
    }
    private int nextId = 4;

    public List<Book> getBooks(){
        return books;
    }

    public Book addBook ( Book book ) {
        book.setId(nextId);
        nextId++;
        books.add(book);
        return book;
    }

    public Book getBookById(int id) {
        Book book = findBookById(id);

        if ( book == null) {
            throw new BookNotFoundException(id);
        }
        return book;
    }

    public Book updateBook ( int id, Book updatedBook){
        Book existingBook = findBookById(id);

        if (existingBook == null){
            throw new BookNotFoundException(id);
        }

        updatedBook.setId(existingBook.getId());

        int index = books.indexOf(existingBook);
        books.set(index, updatedBook);
        return updatedBook;
    }

    public Book deleteBook (int id) {
        Book existingBook = findBookById(id);

        if (existingBook == null){
            throw new BookNotFoundException(id);
        }
        books.remove(existingBook);

        return existingBook;
    }

    public Book updatedBookPartially( int id, Book updatedBook){
            
            Book existingBook = findBookById(id);

            if (existingBook == null){
                throw new BookNotFoundException(id);
            }

            if (updatedBook.getTitle()!=null){
                existingBook.setTitle(updatedBook.getTitle());
            }

            if (updatedBook.getAuthor()!=null){
                existingBook.setAthour(updatedBook.getAuthor());
            }

            return existingBook;
    }








}
