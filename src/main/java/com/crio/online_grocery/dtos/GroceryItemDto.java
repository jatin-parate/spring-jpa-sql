package com.crio.online_grocery.dtos;

import lombok.Data;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
public class GroceryItemDto {
  private Long id;
  @NotBlank()
  private String name;

  @NotBlank()
  private String category;

  @NotNull()
  @Min(value = 0)
  private Double price;

  @NotNull()
  @Min(value = 0)
  private Integer quantity;
}
