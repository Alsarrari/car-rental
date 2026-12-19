
package com.carrental.rental.service;

import com.carrental.car.entity.Car;
import com.carrental.car.entity.CarStatus;
import com.carrental.car.repository.CarRepository;
import com.carrental.common.exception.ResourceNotFoundException;
import com.carrental.common.exception.DuplicateResourceException;
import com.carrental.customer.entity.Customer;
import com.carrental.customer.repository.CustomerRepository;
import com.carrental.employee.entity.Employee;
import com.carrental.employee.repository.EmployeeRepository;
import com.carrental.rental.dto.RentalRequestDTO;
import com.carrental.rental.dto.RentalResponseDTO;
import com.carrental.rental.entity.Rental;
import com.carrental.rental.entity.RentalStatus;
import com.carrental.rental.mapper.RentalMapper;
import com.carrental.rental.repository.RentalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RentalService {

    private final RentalRepository rentalRepository;
    private final CarRepository carRepository;
    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;
    private final RentalMapper rentalMapper;

    @Transactional
    public RentalResponseDTO createRental(RentalRequestDTO dto) {

        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Car not found"));

        if (car.getStatus() != CarStatus.AVAILABLE) {
            throw new DuplicateResourceException("Car is not available");
        }

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found"));

        long days = ChronoUnit.DAYS.between(
                dto.getStartDate(), dto.getEndDate()) + 1;

        BigDecimal totalAmount = car.getDailyPrice()
                .multiply(BigDecimal.valueOf(days));

        Rental rental = Rental.builder()
                .car(car)
                .customer(customer)
                .employee(employee)
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .totalAmount(totalAmount)
                .status(RentalStatus.ACTIVE)
                .build();

        car.setStatus(CarStatus.RENTED);

        Rental savedRental = rentalRepository.save(rental);

        return rentalMapper.toResponseDTO(savedRental);
    }

    public RentalResponseDTO getRentalById(Long id) {

        Rental rental = rentalRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Rental not found"));

        return rentalMapper.toResponseDTO(rental);
    }

    public List<RentalResponseDTO> getAllRentals() {

        return rentalRepository.findAll()
                .stream()
                .map(rentalMapper::toResponseDTO)
                .toList();
    }
    @Transactional
    public void deleteRental(Long id) {

        Rental rental = rentalRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Rental not found"));

        if (rental.getStatus() == RentalStatus.ACTIVE) {
            rental.getCar().setStatus(CarStatus.AVAILABLE);
        }

        rentalRepository.delete(rental);
    }
}
