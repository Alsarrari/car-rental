
package com.carrental.customer.controller;

import com.carrental.common.api.ApiResponse;
import com.carrental.customer.dto.CustomerRequestDTO;
import com.carrental.customer.dto.CustomerResponseDTO;
import com.carrental.customer.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponseDTO>> addCustomer(
            @Valid @RequestBody CustomerRequestDTO dto) {

        CustomerResponseDTO customer = customerService.addCustomer(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true, "Customer added successfully", customer));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponseDTO>> getCustomerById(
            @PathVariable Long id) {

        CustomerResponseDTO customer = customerService.getCustomerById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Customer retrieved successfully", customer));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CustomerResponseDTO>>> getAllCustomers() {

        List<CustomerResponseDTO> customers = customerService.getAllCustomers();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Customers retrieved successfully", customers));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponseDTO>> updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody CustomerRequestDTO dto) {

        CustomerResponseDTO customer =
                customerService.updateCustomer(id, dto);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Customer updated successfully", customer));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(
            @PathVariable Long id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Customer deleted successfully", null));
    }
}
