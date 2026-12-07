package mate.academy.booklibrary.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import mate.academy.booklibrary.dto.BookDto;
import mate.academy.booklibrary.dto.CreateBookRequestDto;
import mate.academy.booklibrary.dto.UpdateBookRequestDto;
import mate.academy.booklibrary.service.BookService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class BookControllerTest {
    @Mock
    private BookService bookService;
    @InjectMocks
    private BookController bookController;

    @Test
    void getAll_returnsBooks() {
        Pageable pageable = Pageable.unpaged();
        Page<BookDto> expected = Page.empty(pageable);

        when(bookService.getAll(pageable)).thenReturn(expected);

        Page<BookDto> actual = bookController.getAll(pageable);

        assertEquals(expected, actual);
        verify(bookService).getAll(pageable);
    }

    @Test
    void getBookById_returnsBook() {
        BookDto expected = new BookDto();

        when(bookService.getBookById(1L)).thenReturn(expected);

        BookDto actual = bookController.getBookById(1L);

        assertEquals(expected, actual);
        verify(bookService).getBookById(1L);
    }

    @Test
    void createBook_returnsCreatedBook() {
        CreateBookRequestDto request = new CreateBookRequestDto();
        BookDto expected = new BookDto();

        when(bookService.createBook(request)).thenReturn(expected);

        BookDto actual = bookController.createBook(request);

        assertEquals(expected, actual);
        verify(bookService).createBook(request);
    }

    @Test
    void deleteBook_deletesBook() {
        bookController.deleteBook(1L);

        verify(bookService).deleteBook(1L);
    }

    @Test
    void updateBook_returnsUpdatedBook() {
        UpdateBookRequestDto request = new UpdateBookRequestDto();
        BookDto expected = new BookDto();

        when(bookService.updateBook(1L, request)).thenReturn(expected);

        BookDto actual = bookController.updateBook(1L, request);

        assertEquals(expected, actual);
        verify(bookService).updateBook(1L, request);
    }
}

