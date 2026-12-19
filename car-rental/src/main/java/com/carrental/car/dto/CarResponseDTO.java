package com.carrental.car.dto;

import com.carrental.car.entity.CarStatus;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarResponseDTO {

    private Long id;
    private String brand;
    private String model;
    private Integer year;
    private String plateNumber;
    private String color;
    private BigDecimal dailyPrice;
    private CarStatus status;
}