
package com.carrental.payment.mapper;

import com.carrental.payment.dto.PaymentResponseDTO;
import com.carrental.payment.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "rentalId", source = "rental.id")
    PaymentResponseDTO toResponseDTO(Payment payment);
}
