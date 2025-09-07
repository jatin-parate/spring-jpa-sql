package com.crio.online_grocery.exchanges;

import com.crio.online_grocery.dtos.CustomerDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetCustomersResponse {
  private List<CustomerDto> customers;
}
