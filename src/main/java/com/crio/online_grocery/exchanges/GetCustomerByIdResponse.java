package com.crio.online_grocery.exchanges;

import com.crio.online_grocery.dto.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

@Data
@AllArgsConstructor
public class GetCustomerByIdResponse {
  @NonNull
  private Customer customer;
}
