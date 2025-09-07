package com.crio.online_grocery.services;

import com.crio.online_grocery.dtos.CustomerDto;
import com.crio.online_grocery.exchanges.GetCustomersResponse;
import com.crio.online_grocery.exchanges.ResourceNotFoundException;
import com.crio.online_grocery.mappers.CustomerMapper;
import com.crio.online_grocery.models.Customer;
import com.crio.online_grocery.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service()
public class CustomerService {
  @Autowired
  private CustomerRepository customerRepository;

  @Autowired
  private CustomerMapper customerMapper;

  public GetCustomersResponse getAll() {
    List<Customer> customers = customerRepository.findAll();

    List<CustomerDto> customerDtos = customers.stream()
        .map(customerMapper::customerToCustomerDto)
        .collect(Collectors.toList());

    return new GetCustomersResponse(customerDtos);
  }

  public CustomerDto getCustomerById(Long id) {
    Customer customer = customerRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    return customerMapper.customerToCustomerDto(customer);
  }

  public CustomerDto createCustomer(CustomerDto customerDto) {
    Customer customer = customerMapper.customerDtoToCustomer(customerDto);
    Customer savedCustomer = customerRepository.save(customer);
    return customerMapper.customerToCustomerDto(savedCustomer);
  }

  public CustomerDto updateCustomer(Long id, CustomerDto customerDto) {
    Customer existingCustomer = customerRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));

    existingCustomer.setName(customerDto.getName());
    existingCustomer.setEmail(customerDto.getEmail());
    existingCustomer.setAddress(customerDto.getAddress());
    existingCustomer.setPhone(customerDto.getPhone());

    Customer updatedCustomer = customerRepository.save(existingCustomer);
    return customerMapper.customerToCustomerDto(updatedCustomer);
  }

  public void deleteCustomer(Long id) {
    if (!customerRepository.existsById(id)) {
      throw new ResourceNotFoundException("Customer not found with id: " + id);
    }
    customerRepository.deleteById(id);
  }
}
