
package com.carrental.payment.controller;

import com.carrental.common.api.ApiResponse;
import com.carrental.payment.dto.PaymentRequestDTO;
import com.carrental.payment.dto.PaymentResponseDTO;
import com.carrental.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<ApiResponse<PaymentResponseDTO>> createPayment(
            @Valid @RequestBody PaymentRequestDTO dto) {

        PaymentResponseDTO payment = paymentService.createPayment(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true, "Payment created successfully", payment));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PaymentResponseDTO>> getPaymentById(
            @PathVariable Long id) {

        PaymentResponseDTO payment = paymentService.getPaymentById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Payment retrieved successfully", payment));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PaymentResponseDTO>>> getAllPayments() {

        List<PaymentResponseDTO> payments = paymentService.getAllPayments();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Payments retrieved successfully", payments));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePayment(
            @PathVariable Long id) {

        paymentService.deletePayment(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true, "Payment deleted successfully", null));
    }
}
