package mate.academy.booklibrary.mapper;

import mate.academy.booklibrary.config.MapStructConfig;
import mate.academy.booklibrary.dto.CategoryDto;
import mate.academy.booklibrary.model.Category;
import org.mapstruct.Mapper;

@Mapper(config = MapStructConfig.class)
public interface CategoryMapper {

    CategoryDto toDto(Category category);

    Category toModel(CategoryDto categoryDto);
}
