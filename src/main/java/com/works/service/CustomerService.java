package com.works.service;

import com.works.dto.CustomerRegisterRequestDto;
import com.works.entity.Customer;
import com.works.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    final private CustomerRepository customerRepository;
    final private ModelMapper modelMapper;
    final private PasswordEncoder passwordEncoder;

    public Customer register(CustomerRegisterRequestDto customerRegisterRequestDto) {
        Customer customer = modelMapper.map(customerRegisterRequestDto, Customer.class);
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        return customerRepository.save(customer);
    }

}
