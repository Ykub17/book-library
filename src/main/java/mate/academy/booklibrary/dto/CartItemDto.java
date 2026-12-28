package mate.academy.booklibrary.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemDto {

    private Long id;
    private Long bookId;
    private String bookTitle;
    private Integer quantity;
}
