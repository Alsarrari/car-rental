package com.carrental.car.mapper;

import com.carrental.car.dto.CarRequestDTO;
import com.carrental.car.dto.CarResponseDTO;
import com.carrental.car.entity.Car;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")

public interface CarMapper {
    Car toEntity(CarRequestDTO dto);

    CarResponseDTO toResponseDTO(Car car);

    @Mapping(target = "id", ignore = true)
    void updateCarFromDTO(CarRequestDTO dto, @MappingTarget Car car);
}
