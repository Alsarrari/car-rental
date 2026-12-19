package com.carrental.car.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarRequestDTO {

    @NotBlank(message = "Brand is required")
    private String brand;

    @NotBlank(message = "Model is required")
    private String model;

    @NotNull(message = "Year is required")
    @Min(value = 2020, message = "Year must be 2000 or later")
    private Integer year;

    @NotBlank(message = "Plate number is required")
    private String plateNumber;

    private String color;

    @NotNull(message = "Daily price is required")
    @DecimalMin(value = "0.01", message = "Daily price must be greater than zero")
    private BigDecimal dailyPrice;

    @NotNull(message = "Car status is required")
    private com.carrental.car.entity.CarStatus status;
}