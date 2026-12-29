package com.example.book_api;
import org.hibernate.annotations.Changelog.Timestamp;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.Mockito.when;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)

class BookServiceTest {
    @Mock 
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test 
    void getBooksTest(){
        when(bookRepository.findAll()).thenReturn(List.of(
            new Book(1, "1984", "George Orwell"),
            new Book(2, "The Hobbit", "J.R.R Tolkin")
        ));
        List<Book> result = bookService.getBooks();
        assertEquals(2, result.size());
        assertEquals("1984", result.get(0).getTitle());

        verify(bookRepository).findAll();
        
    }
}
