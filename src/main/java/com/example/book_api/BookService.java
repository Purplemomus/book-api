package com.example.book_api;
import java.util.List;

import org.springframework.stereotype.Service;

@Service 
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public List<Book> getBooks(){
        return bookRepository.findAll();
    }

    public Book addBook ( Book book ) {
        return bookRepository.save(book);
    }

    public Book getBookById(int id) {
        Book book = bookRepository.findById(id).orElse(null);

        if ( book == null) {
            throw new BookNotFoundException(id);
        }
        return book;
    }

    public Book updateBook ( int id, Book updatedBook){
        Book existingBook = bookRepository.findById(id).orElse(null);

        if (existingBook == null){
            throw new BookNotFoundException(id);
        }

        updatedBook.setId(existingBook.getId());

        
        return bookRepository.save(updatedBook);
    }

    public Book deleteBook (int id) {
        Book existingBook = bookRepository.findById(id).orElse(null);

        if (existingBook == null){
            throw new BookNotFoundException(id);
        }
        bookRepository.delete(existingBook);

        return existingBook;
    }

    public Book updatedBookPartially( int id, Book updatedBook){
            
            Book existingBook = bookRepository.findById(id).orElse(null);

            if (existingBook == null){
                throw new BookNotFoundException(id);
            }

            if (updatedBook.getTitle()!=null){
                existingBook.setTitle(updatedBook.getTitle());
            }

            if (updatedBook.getAuthor()!=null){
                existingBook.setAthour(updatedBook.getAuthor());
            }

            return bookRepository.save(existingBook);
    }








}
