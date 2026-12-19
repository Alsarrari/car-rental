
package com.carrental.rental.dto;

import com.carrental.rental.entity.RentalStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RentalResponseDTO {

    private Long id;

    private Long carId;

    private Long customerId;

    private Long employeeId;

    private LocalDate startDate;

    private LocalDate endDate;

    private BigDecimal totalAmount;

    private RentalStatus status;
}
