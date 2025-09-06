package com.crio.online_grocery.services;

import com.crio.online_grocery.dto.Customer;
import com.crio.online_grocery.exchanges.CreateCustomerRequest;
import com.crio.online_grocery.exchanges.GetCustomerByIdResponse;
import com.crio.online_grocery.exchanges.GetCustomersResponse;
import com.crio.online_grocery.exchanges.PatchCustomerRequest;
import com.crio.online_grocery.repositoryServices.CustomerRepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service()
public class CustomerService {
  @Autowired
  private CustomerRepositoryService customerRepositoryService;

  public GetCustomersResponse getAll() {
    return new GetCustomersResponse(customerRepositoryService.findAllCustomers());
  }

  public GetCustomerByIdResponse getById(int id) {
    Customer result = customerRepositoryService.findById(id);
    if (result == null) return null;
    return new GetCustomerByIdResponse(result);
  }

  public GetCustomerByIdResponse createOne(CreateCustomerRequest requestBody) {
    return new GetCustomerByIdResponse(customerRepositoryService.create(requestBody));
  }

  public GetCustomerByIdResponse updateOne(int id, PatchCustomerRequest requestBody) {
    Customer existingCustomer = customerRepositoryService.findById(id);

    if (existingCustomer == null) {
      return null;
    }

    return new GetCustomerByIdResponse(customerRepositoryService.updateOne(existingCustomer, requestBody));
  }

  public GetCustomerByIdResponse deleteById(long id) {
    Customer customer = customerRepositoryService.findById(id);

    if (customer == null) {
      return null;
    }

    customerRepositoryService.delete(customer);

    return new GetCustomerByIdResponse(customer);
  }
}
