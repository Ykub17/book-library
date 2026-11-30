package mate.academy.booklibrary.repository;

import java.util.Optional;
import mate.academy.booklibrary.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    Optional<CartItem> findByShoppingCartIdAndBookId(Long shoppingCartId, Long bookId);

    Optional<CartItem> findByIdAndShoppingCartUserId(Long cartItemId, Long userId);
}
