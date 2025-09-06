package com.crio.online_grocery.exchanges;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatchCustomerRequest {
  private String name;
  private String address;
  private String phone;
}
