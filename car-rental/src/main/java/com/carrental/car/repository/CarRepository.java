package com.carrental.car.repository;

import com.carrental.car.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car,Long> {
    boolean existsByPlateNumber(String plateNumber);

}
