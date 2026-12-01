package mate.academy.booklibrary.service.impl;

import jakarta.persistence.EntityNotFoundException;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import mate.academy.booklibrary.dto.AddToCartRequestDto;
import mate.academy.booklibrary.dto.ShoppingCartDto;
import mate.academy.booklibrary.dto.UpdateCartItemRequestDto;
import mate.academy.booklibrary.mapper.ShoppingCartMapper;
import mate.academy.booklibrary.model.Book;
import mate.academy.booklibrary.model.CartItem;
import mate.academy.booklibrary.model.ShoppingCart;
import mate.academy.booklibrary.model.User;
import mate.academy.booklibrary.repository.BookRepository;
import mate.academy.booklibrary.repository.CartItemRepository;
import mate.academy.booklibrary.repository.ShoppingCartRepository;
import mate.academy.booklibrary.service.ShoppingCartService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ShoppingCartServiceImpl implements ShoppingCartService {
    private final ShoppingCartRepository shoppingCartRepository;
    private final CartItemRepository cartItemRepository;
    private final BookRepository bookRepository;
    private final ShoppingCartMapper shoppingCartMapper;

    @Override
    public ShoppingCartDto addToCart(User user, AddToCartRequestDto requestDto) {
        ShoppingCart shoppingCart = shoppingCartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Shopping cart not found for user: " + user.getId()
                ));

        Book book = bookRepository.findById(requestDto.getBookId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Book not found with id: " + requestDto.getBookId()
                ));
        Optional<CartItem> cartItem = cartItemRepository.findByShoppingCartIdAndBookId(
                shoppingCart.getId(),
                book.getId()
        );

        CartItem item = cartItem.orElseGet(() -> {
            CartItem newItem = new CartItem();
            newItem.setShoppingCart(shoppingCart);
            newItem.setBook(book);
            newItem.setQuantity(0);
            return newItem;
        });

        item.setQuantity(item.getQuantity() + requestDto.getQuantity());

        cartItemRepository.save(item);

        return shoppingCartMapper.toDto(shoppingCart);
    }

    @Override
    public ShoppingCartDto updateCartItem(
            User user,
            Long cartItemId,
            UpdateCartItemRequestDto requestDto
    ) {
        CartItem cartItem = cartItemRepository
                .findByIdAndShoppingCartUserId(cartItemId, user.getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cart item not found with id: " + cartItemId
                ));

        cartItem.setQuantity(requestDto.getQuantity());

        cartItemRepository.save(cartItem);

        return shoppingCartMapper.toDto(cartItem.getShoppingCart());
    }

    @Override
    public void removeCartItem(User user, Long cartItemId) {
        CartItem cartItem = cartItemRepository
                .findByIdAndShoppingCartUserId(cartItemId, user.getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cart item not found with id: " + cartItemId
                ));

        cartItemRepository.delete(cartItem);
    }

    @Override
    public ShoppingCartDto getCart(User user) {
        return shoppingCartMapper.toDto(
                shoppingCartRepository.findByUserId(user.getId())
                        .orElseThrow(() -> new EntityNotFoundException(
                                "Shopping cart not found for user: " + user.getId()
                        ))
        );
    }

    @Override
    public void createShoppingCart(User user) {
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.setUser(user);
        shoppingCartRepository.save(shoppingCart);
    }
}
