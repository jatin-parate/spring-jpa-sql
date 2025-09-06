package com.crio.online_grocery.repositories;

import com.crio.online_grocery.entities.Customer;

import org.springframework.data.repository.*;

import java.util.List;

public interface CustomerRepository extends Repository<Customer, Long> {
  List<Customer> findAll();

  Customer findById(Long id);

  Customer save(Customer customer);

  void delete(Customer customer);
}
