package com.crio.online_grocery.controllers;

import com.crio.online_grocery.dtos.CustomerDto;
import com.crio.online_grocery.exchanges.GetCustomersResponse;
import com.crio.online_grocery.services.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {
  @Autowired
  private CustomerService customerService;

  @GetMapping
  public ResponseEntity<GetCustomersResponse> getAll() {
    return ResponseEntity.ok().body(customerService.getAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<CustomerDto> getCustomerById(@PathVariable Long id) {
    return ResponseEntity.ok(customerService.getCustomerById(id));
  }

  @PostMapping
  public ResponseEntity<CustomerDto> createCustomer(@Valid @RequestBody CustomerDto customerDto) {
    return ResponseEntity.ok(customerService.createCustomer(customerDto));
  }

  @PutMapping("/{id}")
  public ResponseEntity<CustomerDto> updateCustomer(@PathVariable Long id, @Valid @RequestBody CustomerDto customerDto) {
    return ResponseEntity.ok(customerService.updateCustomer(id, customerDto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
    customerService.deleteCustomer(id);
    return ResponseEntity.noContent().build();
  }
}
