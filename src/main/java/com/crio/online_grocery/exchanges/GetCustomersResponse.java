package com.crio.online_grocery.exchanges;

import com.crio.online_grocery.dto.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

import java.util.List;

@Data()
@AllArgsConstructor()
public class GetCustomersResponse {
  @NonNull()
  private List<Customer> customers;
}
