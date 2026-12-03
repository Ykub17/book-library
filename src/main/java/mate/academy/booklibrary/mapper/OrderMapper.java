package mate.academy.booklibrary.mapper;

import mate.academy.booklibrary.dto.OrderItemDto;
import mate.academy.booklibrary.dto.OrderResponseDto;
import mate.academy.booklibrary.model.Order;
import mate.academy.booklibrary.model.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "user.id", target = "userId")
    OrderResponseDto toDto(Order order);

    @Mapping(source = "book.id", target = "bookId")
    @Mapping(source = "book.title", target = "bookTitle")
    @Mapping(
            target = "subtotal",
            expression = "java(item.getPrice().multiply("
                    + "java.math.BigDecimal.valueOf(item.getQuantity())))"
    )
    OrderItemDto toDto(OrderItem item);
}
