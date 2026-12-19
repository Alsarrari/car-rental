
package com.carrental.payment.service;

import com.carrental.common.exception.DuplicateResourceException;
import com.carrental.common.exception.ResourceNotFoundException;
import com.carrental.payment.dto.PaymentRequestDTO;
import com.carrental.payment.dto.PaymentResponseDTO;
import com.carrental.payment.entity.Payment;
import com.carrental.payment.entity.PaymentStatus;
import com.carrental.payment.mapper.PaymentMapper;
import com.carrental.payment.repository.PaymentRepository;
import com.carrental.rental.entity.Rental;
import com.carrental.rental.repository.RentalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final RentalRepository rentalRepository;
    private final PaymentMapper paymentMapper;

    @Transactional
    public PaymentResponseDTO createPayment(PaymentRequestDTO dto) {

        Rental rental = rentalRepository.findById(dto.getRentalId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Rental not found"));

        if (paymentRepository.existsByRentalId(dto.getRentalId())) {
            throw new DuplicateResourceException(
                    "Payment already exists for this rental");
        }

        Payment payment = Payment.builder()
                .rental(rental)
                .amount(rental.getTotalAmount())
                .status(PaymentStatus.PAID)
                .paymentDate(LocalDateTime.now())
                .build();

        Payment savedPayment = paymentRepository.save(payment);

        return paymentMapper.toResponseDTO(savedPayment);
    }

    public PaymentResponseDTO getPaymentById(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found"));

        return paymentMapper.toResponseDTO(payment);
    }

    public List<PaymentResponseDTO> getAllPayments() {

        return paymentRepository.findAll()
                .stream()
                .map(paymentMapper::toResponseDTO)
                .toList();
    }

    @Transactional
    public void deletePayment(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found"));

        paymentRepository.delete(payment);
    }
}
