package com.crio.online_grocery.repositoryServices;

import com.crio.online_grocery.dto.Customer;
import com.crio.online_grocery.repositories.CustomerRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.modelmapper.ModelMapper;
import org.modelmapper.Provider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service()
public class CustomerRepositoryService {
  @Autowired
  private CustomerRepository customerRepository;

  public List<Customer> findAllCustomers() {
    ObjectMapper mapper = new ObjectMapper();
    return mapper.convertValue(customerRepository.findAll(), new TypeReference<List<Customer>>() {});
  }
}
