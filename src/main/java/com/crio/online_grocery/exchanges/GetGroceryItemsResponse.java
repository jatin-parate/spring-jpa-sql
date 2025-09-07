package com.crio.online_grocery.exchanges;

import com.crio.online_grocery.dtos.GroceryItemDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetGroceryItemsResponse {
  private List<GroceryItemDto> groceryItems;
}
