
package com.carrental.employee.mapper;

import com.carrental.employee.dto.EmployeeRequestDTO;
import com.carrental.employee.dto.EmployeeResponseDTO;
import com.carrental.employee.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    Employee toEntity(EmployeeRequestDTO dto);

    EmployeeResponseDTO toResponseDTO(Employee employee);

    @Mapping(target = "id", ignore = true)
    void updateEmployeeFromDTO(
            EmployeeRequestDTO dto,
            @MappingTarget Employee employee
    );
}
