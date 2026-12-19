package com.carrental.car.controller;

import com.carrental.car.dto.CarRequestDTO;
import com.carrental.car.dto.CarResponseDTO;
import com.carrental.car.service.CarService;
import com.carrental.common.api.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    @PostMapping
    public ResponseEntity<ApiResponse<CarResponseDTO>> addCar(
            @Valid @RequestBody CarRequestDTO dto) {

        CarResponseDTO car = carService.addCar(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Car added successfully", car));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CarResponseDTO>> getCarById(
            @PathVariable Long id) {

        CarResponseDTO car = carService.getCarById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Car retrieved successfully", car));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CarResponseDTO>>> getAllCars() {

        List<CarResponseDTO> cars = carService.getAllCars();

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Cars retrieved successfully", cars));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CarResponseDTO>> updateCar(
            @PathVariable Long id,
            @Valid @RequestBody CarRequestDTO dto) {

        CarResponseDTO car = carService.updateCar(id, dto);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Car updated successfully", car));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCar(
            @PathVariable Long id) {

        carService.deleteCar(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Car deleted successfully", null));
    }
}