package mate.academy.booklibrary.service.impl;

import jakarta.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import mate.academy.booklibrary.dto.CreateOrderRequestDto;
import mate.academy.booklibrary.dto.OrderItemDto;
import mate.academy.booklibrary.dto.OrderResponseDto;
import mate.academy.booklibrary.dto.UpdateOrderStatusRequestDto;
import mate.academy.booklibrary.mapper.OrderMapper;
import mate.academy.booklibrary.model.CartItem;
import mate.academy.booklibrary.model.Order;
import mate.academy.booklibrary.model.OrderItem;
import mate.academy.booklibrary.model.ShoppingCart;
import mate.academy.booklibrary.model.Status;
import mate.academy.booklibrary.model.User;
import mate.academy.booklibrary.repository.CartItemRepository;
import mate.academy.booklibrary.repository.OrderItemRepository;
import mate.academy.booklibrary.repository.OrderRepository;
import mate.academy.booklibrary.repository.ShoppingCartRepository;
import mate.academy.booklibrary.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ShoppingCartRepository shoppingCartRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderResponseDto placeOrder(CreateOrderRequestDto requestDto, User user) {
        ShoppingCart cart = shoppingCartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new EntityNotFoundException("Shopping cart not found"));

        List<CartItem> cartItems = cartItemRepository.findAllByShoppingCartId(cart.getId());

        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Cannot place an order with an empty cart");
        }

        Order order = new Order();
        order.setUser(user);
        order.setStatus(Status.PENDING);
        order.setOrderDate(LocalDateTime.now());
        order.setShippingAddress(requestDto.getShippingAddress());
        order.setTotal(BigDecimal.ZERO);

        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setBook(cartItem.getBook());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getBook().getPrice());

            order.getOrderItems().add(orderItem);

            BigDecimal itemTotal = orderItem.getPrice()
                    .multiply(BigDecimal.valueOf(orderItem.getQuantity()));

            order.setTotal(order.getTotal().add(itemTotal));
        }

        Order savedOrder = orderRepository.save(order);

        cartItemRepository.deleteAll(cartItems);

        return orderMapper.toDto(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrderResponseDto> getOrdersHistory(User user, Pageable pageable) {
        return orderRepository.findAllByUserId(user.getId(), pageable)
                .map(orderMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderItemDto> getOrderItems(Long orderId, User user) {
        findUserOrder(orderId, user.getId());

        return orderItemRepository.findAllByOrderId(orderId)
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public OrderItemDto getOrderItem(Long orderId, Long itemId, User user) {
        findUserOrder(orderId, user.getId());

        OrderItem orderItem = orderItemRepository
                .findByIdAndOrderId(itemId, orderId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Order item not found with id: " + itemId
                ));

        return orderMapper.toDto(orderItem);
    }

    @Override
    public OrderResponseDto updateOrderStatus(
            Long orderId,
            UpdateOrderStatusRequestDto requestDto
    ) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Order not found with id: " + orderId
                ));

        order.setStatus(requestDto.getStatus());

        return orderMapper.toDto(orderRepository.save(order));
    }

    private Order findUserOrder(Long orderId, Long userId) {
        return orderRepository.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Order not found with id: " + orderId
                ));
    }
}
