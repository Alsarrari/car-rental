
package com.carrental.rental.repository;

import com.carrental.rental.entity.Rental;
import com.carrental.rental.entity.RentalStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByCarId(Long carId);

    List<Rental> findByCustomerId(Long customerId);

    List<Rental> findByEmployeeId(Long employeeId);

    boolean existsByCarIdAndStatus(Long carId, RentalStatus status);
}
