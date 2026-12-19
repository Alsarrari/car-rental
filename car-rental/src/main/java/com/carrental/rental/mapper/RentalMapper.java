
package com.carrental.rental.mapper;

import com.carrental.rental.dto.RentalResponseDTO;
import com.carrental.rental.entity.Rental;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RentalMapper {

    @Mapping(target = "carId", source = "car.id")
    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "employeeId", source = "employee.id")
    RentalResponseDTO toResponseDTO(Rental rental);
}
