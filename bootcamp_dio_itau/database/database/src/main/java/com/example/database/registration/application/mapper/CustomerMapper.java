package com.example.database.registration.application.mapper;

import com.example.database.registration.application.dto.CustomerRequestDTO;
import com.example.database.registration.application.dto.CustomerResponseDTO;
import com.example.database.registration.domain.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    @Mapping(target = "adress", source = "adress")
    @Mapping(target = "createdAt", ignore = true)
    Customer toEntity(CustomerRequestDTO customerRequestDTO);

    @Mapping(target = "adress", source = "adress")
    CustomerRequestDTO toRequestDTO(Customer customer);

    @Mapping(target = "adress", source = "adress")
    CustomerResponseDTO toResponseDTO(Customer customer);

    @Mapping(target = "adress", source = "adress")
    List<CustomerResponseDTO> toResponseDTOList(List<Customer> customers);
}
