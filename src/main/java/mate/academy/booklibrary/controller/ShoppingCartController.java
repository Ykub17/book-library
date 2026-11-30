
package mate.academy.booklibrary.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mate.academy.booklibrary.dto.AddToCartRequestDto;
import mate.academy.booklibrary.dto.ShoppingCartDto;
import mate.academy.booklibrary.dto.UpdateCartItemRequestDto;
import mate.academy.booklibrary.model.User;
import mate.academy.booklibrary.service.ShoppingCartService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class ShoppingCartController {

    private final ShoppingCartService shoppingCartService;

    @GetMapping
    @Operation(summary = "Get user's shopping cart")
    public ShoppingCartDto getCart(
            @AuthenticationPrincipal User user
    ) {
        return shoppingCartService.getCart(user);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Add book to shopping cart")
    public ShoppingCartDto addToCart(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody AddToCartRequestDto requestDto
    ) {
        return shoppingCartService.addToCart(user, requestDto);
    }

    @PutMapping("/items/{cartItemId}")
    @Operation(summary = "Update cart item quantity")
    public ShoppingCartDto updateCartItem(
            @AuthenticationPrincipal User user,
            @PathVariable Long cartItemId,
            @Valid @RequestBody UpdateCartItemRequestDto requestDto
    ) {
        return shoppingCartService.updateCartItem(user, cartItemId, requestDto);
    }

    @DeleteMapping("/items/{cartItemId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remove item from shopping cart")
    public void removeCartItem(
            @AuthenticationPrincipal User user,
            @PathVariable Long cartItemId
    ) {
        shoppingCartService.removeCartItem(user, cartItemId);
    }
}

