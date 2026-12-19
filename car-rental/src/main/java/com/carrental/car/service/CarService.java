package com.carrental.car.service;

import com.carrental.car.dto.CarRequestDTO;
import com.carrental.car.dto.CarResponseDTO;
import com.carrental.car.entity.Car;
import com.carrental.car.mapper.CarMapper;
import com.carrental.car.repository.CarRepository;
import com.carrental.common.exception.DuplicateResourceException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.carrental.common.exception.ResourceNotFoundException;
import com.carrental.common.exception.DuplicateResourceException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;
    private final CarMapper carMapper;

    public CarResponseDTO addCar(CarRequestDTO dto) {

        if (carRepository.existsByPlateNumber(dto.getPlateNumber())) {
            throw new DuplicateResourceException("Plate number already exists");
        }

        Car car = carMapper.toEntity(dto);

        Car savedCar = carRepository.save(car);

        return carMapper.toResponseDTO(savedCar);
    }

    public CarResponseDTO getCarById(Long id) {

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found"));

        return carMapper.toResponseDTO(car);
    }

    public List<CarResponseDTO> getAllCars() {

        return carRepository.findAll()
                .stream()
                .map(carMapper::toResponseDTO)
                .toList();
    }

    public CarResponseDTO updateCar(Long id, CarRequestDTO dto) {

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found"));

        if (!car.getPlateNumber().equals(dto.getPlateNumber())
                && carRepository.existsByPlateNumber(dto.getPlateNumber())) {
            throw new DuplicateResourceException("Plate number already exists");
        }

        carMapper.updateCarFromDTO(dto, car);

        Car updatedCar = carRepository.save(car);

        return carMapper.toResponseDTO(updatedCar);
    }

    public void deleteCar(Long id) {

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found"));

        carRepository.delete(car);
    }
}