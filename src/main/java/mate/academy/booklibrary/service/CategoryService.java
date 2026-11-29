package mate.academy.booklibrary.service;

import java.util.List;
import mate.academy.booklibrary.dto.BookDtoWithoutCategoryIds;
import mate.academy.booklibrary.dto.CategoryDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {

    List<CategoryDto> findAll();

    CategoryDto getById(Long id);

    CategoryDto save(CategoryDto categoryDto);

    CategoryDto update(Long id, CategoryDto categoryDto);

    void deleteById(Long id);

    Page<BookDtoWithoutCategoryIds> getBooksByCategoryId(
            Long categoryId,
            Pageable pageable
    );
}
