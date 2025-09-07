package com.crio.online_grocery.dtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {
  private Long id;

  @NotNull(message = "Customer ID is mandatory")
  private Long customerId;

  @NotEmpty(message = "Grocery item IDs are mandatory")
  private List<Long> groceryItemIds;

  @NotNull(message = "Order date is mandatory")
  private LocalDate orderDate;

  private double totalPrice;
}
