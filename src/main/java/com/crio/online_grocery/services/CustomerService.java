package com.crio.online_grocery.services;

import com.crio.online_grocery.exchanges.GetCustomersResponse;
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
}
