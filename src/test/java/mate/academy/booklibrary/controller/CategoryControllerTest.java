package mate.academy.booklibrary.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import mate.academy.booklibrary.dto.BookDtoWithoutCategoryIds;
import mate.academy.booklibrary.dto.CategoryDto;
import mate.academy.booklibrary.dto.CategoryRequestDto;
import mate.academy.booklibrary.service.CategoryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class CategoryControllerTest {
    @Mock
    private CategoryService categoryService;
    @InjectMocks
    private CategoryController categoryController;

    @Test
    void getAll_returnsCategories() {
        List<CategoryDto> expected = List.of(new CategoryDto());

        when(categoryService.findAll()).thenReturn(expected);

        List<CategoryDto> actual = categoryController.getAll();

        assertEquals(expected, actual);
        verify(categoryService).findAll();
    }

    @Test
    void getById_returnsCategory() {
        CategoryDto expected = new CategoryDto();

        when(categoryService.getById(1L)).thenReturn(expected);

        CategoryDto actual = categoryController.getById(1L);

        assertEquals(expected, actual);
        verify(categoryService).getById(1L);
    }

    @Test
    void create_returnsCreatedCategory() {
        CategoryRequestDto request = new CategoryRequestDto();
        CategoryDto expected = new CategoryDto();

        when(categoryService.save(request)).thenReturn(expected);

        CategoryDto actual = categoryController.create(request);

        assertEquals(expected, actual);
        verify(categoryService).save(request);
    }

    @Test
    void update_returnsUpdatedCategory() {
        CategoryRequestDto request = new CategoryRequestDto();
        CategoryDto expected = new CategoryDto();

        when(categoryService.update(1L, request)).thenReturn(expected);

        CategoryDto actual = categoryController.update(1L, request);

        assertEquals(expected, actual);
        verify(categoryService).update(1L, request);
    }

    @Test
    void delete_deletesCategory() {
        categoryController.delete(1L);

        verify(categoryService).deleteById(1L);
    }

    @Test
    void getBooksByCategoryId_returnsBooks() {
        Pageable pageable = Pageable.unpaged();
        Page<BookDtoWithoutCategoryIds> expected = Page.empty(pageable);

        when(categoryService.getBooksByCategoryId(1L, pageable))
                .thenReturn(expected);

        Page<BookDtoWithoutCategoryIds> actual =
                categoryController.getBooksByCategoryId(1L, pageable);

        assertEquals(expected, actual);
        verify(categoryService).getBooksByCategoryId(1L, pageable);
    }
}

