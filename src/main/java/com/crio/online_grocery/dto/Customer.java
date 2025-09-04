package com.crio.online_grocery.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Data()
@NoArgsConstructor()
@JsonIgnoreProperties(ignoreUnknown = true)
@AllArgsConstructor()
public class Customer {
  private @NonNull() Long id;
  private @NonNull() String firstName;
  private @NonNull() String lastName;
  private @NonNull() String email;
}
