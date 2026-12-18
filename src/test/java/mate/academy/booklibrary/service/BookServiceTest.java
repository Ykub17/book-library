package mate.academy.booklibrary.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import mate.academy.booklibrary.dto.BookDto;
import mate.academy.booklibrary.dto.CreateBookRequestDto;
import mate.academy.booklibrary.dto.UpdateBookRequestDto;
import mate.academy.booklibrary.exception.EntityNotFoundException;
import mate.academy.booklibrary.mapper.BookMapper;
import mate.academy.booklibrary.model.Book;
import mate.academy.booklibrary.repository.BookRepository;
import mate.academy.booklibrary.repository.CategoryRepository;
import mate.academy.booklibrary.service.impl.BookServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {
    @Mock
    private BookRepository bookRepository;
    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private BookMapper bookMapper;
    @InjectMocks
    private BookServiceImpl bookService;

    @Test
    void getAll_returnsBooks() {
        Pageable pageable = Pageable.unpaged();
        Book book = new Book();
        BookDto bookDto = new BookDto();
        Page<Book> books = new PageImpl<>(List.of(book));

        when(bookRepository.findAll(pageable)).thenReturn(books);
        when(bookMapper.toDto(book)).thenReturn(bookDto);

        Page<BookDto> actual = bookService.getAll(pageable);

        assertEquals(1, actual.getTotalElements());
        assertEquals(bookDto, actual.getContent().get(0));
    }

    @Test
    void getBookById_existingBook_returnsDto() {
        Book book = new Book();
        BookDto expected = new BookDto();

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookMapper.toDto(book)).thenReturn(expected);

        BookDto actual = bookService.getBookById(1L);

        assertNotNull(actual);
        assertEquals(expected, actual);
    }

    @Test
    void getBookById_nonExistingBook_throwsException() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(
                EntityNotFoundException.class,
                () -> bookService.getBookById(1L)
        );
    }

    @Test
    void deleteBook_existingBook_deletesBook() {
        Book book = new Book();

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        bookService.deleteBook(1L);

        verify(bookRepository).delete(book);
    }

    @Test
    void deleteBook_nonExistingBook_throwsException() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(
                EntityNotFoundException.class,
                () -> bookService.deleteBook(1L)
        );
    }

    @Test
    void createBook_validRequest_returnsDto() {
        CreateBookRequestDto request = new CreateBookRequestDto();
        request.setCategoryIds(List.of());

        Book book = new Book();
        BookDto expected = new BookDto();

        when(bookMapper.toModel(request)).thenReturn(book);
        when(bookRepository.save(book)).thenReturn(book);
        when(bookMapper.toDto(book)).thenReturn(expected);

        BookDto actual = bookService.createBook(request);

        assertEquals(expected, actual);
        verify(bookRepository).save(book);
    }

    @Test
    void updateBook_existingBook_returnsUpdatedDto() {
        UpdateBookRequestDto request = new UpdateBookRequestDto();
        request.setCategoryIds(List.of());

        Book book = new Book();
        BookDto expected = new BookDto();

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.save(book)).thenReturn(book);
        when(bookMapper.toDto(book)).thenReturn(expected);

        BookDto actual = bookService.updateBook(1L, request);

        assertEquals(expected, actual);
        verify(bookMapper).updateBook(request, book);
        verify(bookRepository).save(book);
    }

    @Test
    void updateBook_nonExistingBook_throwsException() {
        UpdateBookRequestDto request = new UpdateBookRequestDto();

        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(
                EntityNotFoundException.class,
                () -> bookService.updateBook(1L, request)
        );
    }
}

