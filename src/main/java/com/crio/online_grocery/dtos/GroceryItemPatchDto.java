package com.crio.online_grocery.dtos;

import lombok.Data;

@Data
public class GroceryItemPatchDto {
  private String name;
  private String category;
  private Double price;
  private Integer quantity;
}
