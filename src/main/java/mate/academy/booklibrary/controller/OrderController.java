
package mate.academy.booklibrary.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import mate.academy.booklibrary.dto.CreateOrderRequestDto;
import mate.academy.booklibrary.dto.OrderItemDto;
import mate.academy.booklibrary.dto.OrderResponseDto;
import mate.academy.booklibrary.dto.UpdateOrderStatusRequestDto;
import mate.academy.booklibrary.model.User;
import mate.academy.booklibrary.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Order management API")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Place an order", description = "Creates an order from shopping cart")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Order created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid order data")
    })
    public OrderResponseDto placeOrder(
            @Valid @RequestBody CreateOrderRequestDto requestDto,
            @AuthenticationPrincipal User user
    ) {
        return orderService.placeOrder(requestDto, user);
    }

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get order history", description = "Returns user's paginated orders")
    @ApiResponse(responseCode = "200", description = "Orders retrieved successfully")
    public Page<OrderResponseDto> getOrdersHistory(
            Pageable pageable,
            @AuthenticationPrincipal User user
    ) {
        return orderService.getOrdersHistory(user, pageable);
    }

    @GetMapping("/{orderId}/items")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get order items", description = "Returns all items of an order")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Items retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Order not found")
    })
    public List<OrderItemDto> getOrderItems(
            @Parameter(description = "Order ID", example = "1")
            @PathVariable Long orderId,
            @AuthenticationPrincipal User user
    ) {
        return orderService.getOrderItems(orderId, user);
    }

    @GetMapping("/{orderId}/items/{itemId}")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Get order item", description = "Returns a specific item of an order")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Item retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Order or item not found")
    })
    public OrderItemDto getOrderItem(
            @Parameter(description = "Order ID", example = "1")
            @PathVariable Long orderId,
            @Parameter(description = "Order item ID", example = "1")
            @PathVariable Long itemId,
            @AuthenticationPrincipal User user
    ) {
        return orderService.getOrderItem(orderId, itemId, user);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update order status", description = "Changes the status of an order")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Order status updated successfully"),
            @ApiResponse(responseCode = "404", description = "Order not found")
    })
    public OrderResponseDto updateOrderStatus(
            @Parameter(description = "Order ID", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody UpdateOrderStatusRequestDto requestDto
    ) {
        return orderService.updateOrderStatus(id, requestDto);
    }
}

