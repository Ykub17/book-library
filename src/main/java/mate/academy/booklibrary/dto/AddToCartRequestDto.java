package mate.academy.booklibrary.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddToCartRequestDto {

    @NotNull
    private Long bookId;

    @NotNull
    @Positive
    private Integer quantity;
}

