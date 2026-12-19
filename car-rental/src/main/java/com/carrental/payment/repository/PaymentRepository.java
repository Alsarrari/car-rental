
package com.carrental.payment.repository;

import com.carrental.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByRentalId(Long rentalId);

    boolean existsByRentalId(Long rentalId);
}
