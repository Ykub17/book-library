package mate.academy.booklibrary.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import mate.academy.booklibrary.model.Status;

@Getter
@Setter
public class UpdateOrderStatusRequestDto {
    @NotNull
    private Status status;
}
