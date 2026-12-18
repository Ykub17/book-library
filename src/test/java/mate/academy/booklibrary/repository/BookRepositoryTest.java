package mate.academy.booklibrary.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import mate.academy.booklibrary.AbstractIntegrationTest;
import mate.academy.booklibrary.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class BookRepositoryTest extends AbstractIntegrationTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void findAll_returnsAllBooks() {
        Book book = createBook("9781234567890", "Test Book");
        bookRepository.save(book);

        List<Book> books = bookRepository.findAll();

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Test Book");
    }

    @Test
    void findAllByCategoriesId_returnsEmptyPageWhenCategoryDoesNotExist() {
        Page<Book> result = bookRepository.findAllByCategoriesId(
                999L, PageRequest.of(0, 10));

        assertThat(result).isEmpty();
    }

    private Book createBook(String isbn, String title) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor("Test Author");
        book.setIsbn(isbn);
        book.setPrice(new BigDecimal("19.99"));
        book.setDescription("Test description");
        book.setCoverImage("test.jpg");
        return book;
    }
}
