package com.crio.online_grocery.exchanges;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.validation.annotation.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCustomerRequest {
  private String name;
  private String email;
  private String address;
  private String phone;
}
