package com.crio.online_grocery.controllers;

import com.crio.online_grocery.dto.Customer;
import com.crio.online_grocery.exchanges.GetCustomersResponse;
import com.crio.online_grocery.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
  @Autowired
  private CustomerService customerService;

  @GetMapping
  public ResponseEntity<GetCustomersResponse> getAllCustomers(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(defaultValue = "id") String sortBy
  ) {
    GetCustomersResponse response = customerService.getAll();

    return ResponseEntity.ok().body(response);
  }
}
