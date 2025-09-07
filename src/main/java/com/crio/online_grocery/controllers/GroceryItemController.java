package com.crio.online_grocery.controllers;

import com.crio.online_grocery.dtos.GroceryItemDto;
import com.crio.online_grocery.dtos.GroceryItemPatchDto;
import com.crio.online_grocery.exchanges.GetGroceryItemsResponse;
import com.crio.online_grocery.services.GroceryItemService;
import jakarta.validation.Valid;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/grocery-items")
public class GroceryItemController {

  @Autowired
  private GroceryItemService groceryItemService;

  @GetMapping
  public ResponseEntity<GetGroceryItemsResponse> getAll() {
    return ResponseEntity.ok(groceryItemService.getAllGroceryItems());
  }

  @GetMapping("/{id}")
  public ResponseEntity<GroceryItemDto> getGroceryItemById(@PathVariable Long id) {
    return ResponseEntity.ok(groceryItemService.getGroceryItemById(id));
  }

  @PostMapping
  public ResponseEntity<GroceryItemDto> createOne(@Valid @RequestBody GroceryItemDto groceryItemDto) {
    return ResponseEntity.ok(groceryItemService.createGroceryItem(groceryItemDto));
  }

  @PutMapping("/{id}")
  public ResponseEntity<GroceryItemDto> updateGroceryItem(@PathVariable Long id, @Valid @NonNull @RequestBody GroceryItemDto groceryItemDto) {
    return ResponseEntity.ok(groceryItemService.updateGroceryItem(id, groceryItemDto));
  }

  @PatchMapping("/{id}")
  public ResponseEntity<GroceryItemDto> patchGroceryItem(@PathVariable Long id, @RequestBody GroceryItemPatchDto groceryItemPatchDto) {
    return ResponseEntity.ok(groceryItemService.patchGroceryItem(id, groceryItemPatchDto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteGroceryItem(@PathVariable Long id) {
    groceryItemService.deleteGroceryItem(id);
    return ResponseEntity.noContent().build();
  }
}
