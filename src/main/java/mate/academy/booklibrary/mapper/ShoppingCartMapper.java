package mate.academy.booklibrary.mapper;

import mate.academy.booklibrary.config.MapStructConfig;
import mate.academy.booklibrary.dto.ShoppingCartDto;
import mate.academy.booklibrary.model.ShoppingCart;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
        config = MapStructConfig.class,
        uses = CartItemMapper.class
)
public interface ShoppingCartMapper {

    @Mapping(target = "userId", source = "user.id")
    ShoppingCartDto toDto(ShoppingCart shoppingCart);
}
