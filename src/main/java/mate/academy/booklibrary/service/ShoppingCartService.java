package mate.academy.booklibrary.service;

import mate.academy.booklibrary.dto.AddToCartRequestDto;
import mate.academy.booklibrary.dto.ShoppingCartDto;
import mate.academy.booklibrary.dto.UpdateCartItemRequestDto;
import mate.academy.booklibrary.model.User;

public interface ShoppingCartService {

    void createShoppingCart(User user);

    ShoppingCartDto getCart(User user);

    ShoppingCartDto addToCart(User user, AddToCartRequestDto requestDto);

    ShoppingCartDto updateCartItem(
            User user,
            Long cartItemId,
            UpdateCartItemRequestDto requestDto
    );

    void removeCartItem(User user, Long cartItemId);
}
