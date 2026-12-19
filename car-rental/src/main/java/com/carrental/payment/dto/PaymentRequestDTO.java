
package com.carrental.payment.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestDTO {

    @NotNull(message = "Rental ID is required")
    @Positive(message = "Rental ID must be positive")
    private Long rentalId;
}
