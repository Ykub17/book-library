package mate.academy.booklibrary.service;

import mate.academy.booklibrary.dto.CreateOrderRequestDto;
import mate.academy.booklibrary.dto.OrderItemDto;
import mate.academy.booklibrary.dto.OrderResponseDto;
import mate.academy.booklibrary.dto.UpdateOrderStatusRequestDto;
import mate.academy.booklibrary.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    OrderResponseDto placeOrder(CreateOrderRequestDto requestDto, User user);

    Page<OrderResponseDto> getOrdersHistory(User user, Pageable pageable);

    java.util.List<OrderItemDto> getOrderItems(Long orderId, User user);

    OrderItemDto getOrderItem(Long orderId, Long itemId, User user);

    OrderResponseDto updateOrderStatus(
            Long orderId,
            UpdateOrderStatusRequestDto requestDto
    );
}
