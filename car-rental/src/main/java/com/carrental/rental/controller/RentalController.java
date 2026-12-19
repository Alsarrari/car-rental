
package com.carrental.rental.controller;

import com.carrental.common.api.ApiResponse;
import com.carrental.rental.dto.RentalRequestDTO;
import com.carrental.rental.dto.RentalResponseDTO;
import com.carrental.rental.service.RentalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    @PostMapping
    public ResponseEntity<ApiResponse<RentalResponseDTO>> createRental(
            @Valid @RequestBody RentalRequestDTO dto) {

        RentalResponseDTO rental = rentalService.createRental(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true, "Rental created successfully", rental));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RentalResponseDTO>> getRentalById(
            @PathVariable Long id) {

        RentalResponseDTO rental = rentalService.getRentalById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Rental retrieved successfully", rental));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RentalResponseDTO>>> getAllRentals() {

        List<RentalResponseDTO> rentals = rentalService.getAllRentals();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Rentals retrieved successfully", rentals));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteRental(
            @PathVariable Long id) {

        rentalService.deleteRental(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Rental deleted successfully", null));
    }
}
