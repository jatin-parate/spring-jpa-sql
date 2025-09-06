package com.crio.online_grocery.controllers;

import com.crio.online_grocery.dto.Customer;
import com.crio.online_grocery.exchanges.CreateCustomerRequest;
import com.crio.online_grocery.exchanges.GetCustomerByIdResponse;
import com.crio.online_grocery.exchanges.GetCustomersResponse;
import com.crio.online_grocery.exchanges.PatchCustomerRequest;
import com.crio.online_grocery.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

  @GetMapping(path = "{id}")
  public ResponseEntity<GetCustomerByIdResponse> getCustomerById(@PathVariable(name = "id") int id) {
    return ResponseEntity.ok().body(customerService.getById(id));
  }

  @PostMapping()
  public ResponseEntity<GetCustomerByIdResponse> createCustomer(@RequestBody(required = true) CreateCustomerRequest requestBody) {
    return ResponseEntity.ok().body(customerService.createOne(requestBody));
  }

  @PatchMapping(path = "{id}")
  public ResponseEntity<GetCustomerByIdResponse> updateCustomer(@RequestBody() PatchCustomerRequest requestBody, @PathVariable(name = "id") int id) {
    return ResponseEntity.ok().body(customerService.updateOne(id, requestBody));
  }

  @DeleteMapping(path = "{id}")
  public ResponseEntity<GetCustomerByIdResponse> deleteById(@PathVariable(name = "id") long id) {
    return ResponseEntity.ok().body(customerService.deleteById(id));
  }
}
