package mate.academy.booklibrary.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import mate.academy.booklibrary.dto.BookDtoWithoutCategoryIds;
import mate.academy.booklibrary.dto.CategoryDto;
import mate.academy.booklibrary.exception.EntityNotFoundException;
import mate.academy.booklibrary.mapper.BookMapper;
import mate.academy.booklibrary.mapper.CategoryMapper;
import mate.academy.booklibrary.model.Category;
import mate.academy.booklibrary.repository.BookRepository;
import mate.academy.booklibrary.repository.CategoryRepository;
import mate.academy.booklibrary.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {
    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private BookRepository bookRepository;
    @Mock
    private CategoryMapper categoryMapper;
    @Mock
    private BookMapper bookMapper;
    @InjectMocks
    private CategoryServiceImpl categoryService;

    @Test
    void getById_existingCategory_returnsDto() {
        Category category = new Category();
        CategoryDto expected = new CategoryDto();

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(categoryMapper.toDto(category)).thenReturn(expected);

        CategoryDto actual = categoryService.getById(1L);

        assertNotNull(actual);
        assertEquals(expected, actual);
    }

    @Test
    void getById_nonExistingCategory_throwsException() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(
                EntityNotFoundException.class,
                () -> categoryService.getById(1L)
        );
    }

    @Test
    void deleteById_existingCategory_deletesCategory() {
        Category category = new Category();

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));

        categoryService.deleteById(1L);

        verify(categoryRepository).delete(category);
    }

    @Test
    void findAll_returnsCategories() {
        when(categoryRepository.findAll()).thenReturn(List.of());

        List<CategoryDto> actual = categoryService.findAll();

        assertNotNull(actual);
        assertEquals(0, actual.size());
    }

    @Test
    void getBooksByCategoryId_existingCategory_returnsBooks() {
        Pageable pageable = Pageable.unpaged();
        Page<BookDtoWithoutCategoryIds> expected = Page.empty(pageable);

        when(categoryRepository.existsById(1L)).thenReturn(true);
        when(bookRepository.findAllByCategoriesId(1L, pageable))
                .thenReturn(Page.empty(pageable));

        Page<BookDtoWithoutCategoryIds> actual =
                categoryService.getBooksByCategoryId(1L, pageable);

        assertEquals(expected, actual);
    }

    @Test
    void getBooksByCategoryId_nonExistingCategory_throwsException() {
        Pageable pageable = Pageable.unpaged();

        when(categoryRepository.existsById(1L)).thenReturn(false);

        assertThrows(
                EntityNotFoundException.class,
                () -> categoryService.getBooksByCategoryId(1L, pageable)
        );
    }
}

