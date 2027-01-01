package com.example.database.registration.application.service;


import com.example.database.registration.application.dto.CustomerRequestDTO;
import com.example.database.registration.application.dto.CustomerResponseDTO;
import com.example.database.registration.application.mapper.CustomerMapper;
import com.example.database.registration.domain.Customer;
import com.example.database.registration.domain.CustomerNotFoundException;
import com.example.database.registration.infra.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public CustomerService(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository=customerRepository;
        this.customerMapper=customerMapper;
    }

    public List<CustomerResponseDTO> getAllCustomers(){
        return customerMapper.toResponseDTOList(customerRepository.findAll());
    }

    public CustomerResponseDTO getCustomerById(Long id){
        Customer customer = getCustomer(id);
        return customerMapper.toResponseDTO(customer);
    }

    public List<CustomerResponseDTO> getCustomersByFirstName(String firstName){
        List<Customer> customers = customerRepository.findByFirstName(firstName)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with first name: " + firstName));
        return customerMapper.toResponseDTOList(customers);
    }

    public CustomerResponseDTO createCustomer(CustomerRequestDTO customerRequestDTO){
        Customer customer = customerMapper.toEntity(customerRequestDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return customerMapper.toResponseDTO(savedCustomer);
    }

    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO customerRequestDTO){
        Customer existingCustomer = getCustomer(id);
        existingCustomer.setEmail(customerRequestDTO.email());
        existingCustomer.setFirstName(customerRequestDTO.firstName());
        existingCustomer.setLastName(customerRequestDTO.lastName());
        Customer updatedCustomer = customerRepository.save(existingCustomer);
        return customerMapper.toResponseDTO(updatedCustomer);
    }

    public void deleteCustomer(Long id){
        this.customerRepository.deleteById(id);
    }

    private Customer getCustomer(Long id){
        return this.customerRepository.findById(id).orElseThrow(
                ()-> new CustomerNotFoundException("Customer not found with id: " + id)
        );
    }

}


