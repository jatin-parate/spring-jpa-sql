package com.crio.online_grocery.repositoryServices;

import com.crio.online_grocery.dto.Customer;
import com.crio.online_grocery.exchanges.CreateCustomerRequest;
import com.crio.online_grocery.exchanges.PatchCustomerRequest;
import com.crio.online_grocery.repositories.CustomerRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service()
public class CustomerRepositoryService {
  @Autowired
  private CustomerRepository customerRepository;
  private final ObjectMapper mapper = new ObjectMapper();

  public List<Customer> findAllCustomers() {
    return mapper.convertValue(customerRepository.findAll(), new TypeReference<>() {});
  }

  public Customer findById(long id) {
    com.crio.online_grocery.entities.Customer customer = customerRepository.findById( id);

    if (null == customer) {
      throw new ResponseStatusException(NOT_FOUND, "Unable to find resource");
    }

    return mapper.convertValue(customer, Customer.class);
  }

  public Customer create(CreateCustomerRequest body) {
    com.crio.online_grocery.entities.Customer customer = new com.crio.online_grocery.entities.Customer();
    customer.setName(body.getName());
    customer.setPhone(body.getPhone());
    customer.setAddress(body.getAddress());
    customer.setEmail(body.getEmail());

    return mapper.convertValue(customerRepository.save(customer), Customer.class);
  }

  public Customer updateOne(Customer existingCustomer, PatchCustomerRequest requestBody) {
    com.crio.online_grocery.entities.Customer customer = mapper.convertValue(existingCustomer, com.crio.online_grocery.entities.Customer.class);
    System.out.println(customer);

    if (requestBody.getName() != null) {
      customer.setName(requestBody.getName());
    }

    if (requestBody.getPhone() != null) {
      customer.setPhone(requestBody.getName());
    }

    if (requestBody.getAddress() != null) {
      customer.setAddress(requestBody.getAddress());
    }

    return mapper.convertValue(this.customerRepository.save(customer), Customer.class);
  }

  public void delete(Customer customer) {
    customerRepository.delete(mapper.convertValue(customer, com.crio.online_grocery.entities.Customer.class));
  }
}
