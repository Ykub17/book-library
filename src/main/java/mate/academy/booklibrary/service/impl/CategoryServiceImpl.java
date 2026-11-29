package mate.academy.booklibrary.service.impl;

import java.util.List;
import lombok.RequiredArgsConstructor;
import mate.academy.booklibrary.dto.BookDtoWithoutCategoryIds;
import mate.academy.booklibrary.dto.CategoryDto;
import mate.academy.booklibrary.dto.CategoryRequestDto;
import mate.academy.booklibrary.exception.EntityNotFoundException;
import mate.academy.booklibrary.mapper.BookMapper;
import mate.academy.booklibrary.mapper.CategoryMapper;
import mate.academy.booklibrary.model.Category;
import mate.academy.booklibrary.repository.BookRepository;
import mate.academy.booklibrary.repository.CategoryRepository;
import mate.academy.booklibrary.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final BookRepository bookRepository;
    private final CategoryMapper categoryMapper;
    private final BookMapper bookMapper;

    @Override
    public List<CategoryDto> findAll() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toDto)
                .toList();
    }

    @Override
    public CategoryDto getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category not found with id: " + id
                ));

        return categoryMapper.toDto(category);
    }

    @Override
    public CategoryDto save(CategoryRequestDto categoryRequestDto) {
        Category category = categoryMapper.toModel(categoryRequestDto);

        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toDto(savedCategory);
    }

    @Override
    public CategoryDto update(Long id, CategoryRequestDto categoryRequestDto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category not found with id: " + id
                ));

        categoryMapper.updateCategoryFromDto(categoryRequestDto, category);

        Category updatedCategory = categoryRepository.save(category);
        return categoryMapper.toDto(updatedCategory);
    }

    @Override
    public void deleteById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category not found with id: " + id
                ));

        categoryRepository.delete(category);
    }

    @Override
    public Page<BookDtoWithoutCategoryIds> getBooksByCategoryId(
            Long categoryId,
            Pageable pageable
    ) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new EntityNotFoundException(
                    "Category not found with id: " + categoryId
            );
        }

        return bookRepository.findAllByCategoriesId(categoryId, pageable)
                .map(bookMapper::toDtoWithoutCategories);
    }
}
