package com.crio.online_grocery.services;

import com.crio.online_grocery.dtos.GroceryItemDto;
import com.crio.online_grocery.dtos.GroceryItemPatchDto;
import com.crio.online_grocery.exchanges.GetGroceryItemsResponse;
import com.crio.online_grocery.exchanges.ResourceNotFoundException;
import com.crio.online_grocery.mappers.GroceryItemMapper;
import com.crio.online_grocery.models.GroceryItem;
import com.crio.online_grocery.repositories.GroceryItemRepository;
import jakarta.validation.Valid;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GroceryItemService {
  @Autowired
  private GroceryItemRepository groceryItemRepository;

  @Autowired
  private GroceryItemMapper groceryItemMapper;

  public GetGroceryItemsResponse getAllGroceryItems() {
    List<GroceryItem> groceryItems = groceryItemRepository.findAll();
    List<GroceryItemDto> groceryItemDtos = groceryItems.stream()
        .map(groceryItemMapper::groceryItemToGroceryItemDto)
        .collect(Collectors.toList());
    return new GetGroceryItemsResponse(groceryItemDtos);
  }

  public GroceryItemDto getGroceryItemById(Long id) {
    GroceryItem groceryItem = groceryItemRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Grocery item not found with id: " + id));
    return groceryItemMapper.groceryItemToGroceryItemDto(groceryItem);
  }

  public GroceryItemDto createGroceryItem(GroceryItemDto groceryItemDto) {
    GroceryItem groceryItem = groceryItemMapper.groceryItemDtoToGroceryItem(groceryItemDto);
    GroceryItem savedGroceryItem = groceryItemRepository.save(groceryItem);
    return groceryItemMapper.groceryItemToGroceryItemDto(savedGroceryItem);
  }

  public void deleteGroceryItem(Long id) {
    if (!groceryItemRepository.existsById(id)) {
      throw new ResourceNotFoundException("Grocery item not found with id: " + id);
    }
    groceryItemRepository.deleteById(id);
  }

  public GroceryItemDto updateGroceryItem(Long id, @NonNull GroceryItemDto groceryItemDto) {
    GroceryItem existingGroceryItem = groceryItemRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Grocery item not found with id: " + id));

    existingGroceryItem.setName(groceryItemDto.getName());
    existingGroceryItem.setCategory(groceryItemDto.getCategory());
    existingGroceryItem.setPrice(groceryItemDto.getPrice());
    existingGroceryItem.setQuantity(groceryItemDto.getQuantity());

    GroceryItem updatedGroceryItem = groceryItemRepository.save(existingGroceryItem);
    return groceryItemMapper.groceryItemToGroceryItemDto(updatedGroceryItem);
  }

  public GroceryItemDto patchGroceryItem(Long id, GroceryItemPatchDto groceryItemPatchDto) {
    GroceryItem existingGroceryItem = groceryItemRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Grocery item not found with id: " + id));

    groceryItemMapper.updateGroceryItemFromDto(groceryItemPatchDto, existingGroceryItem);

    GroceryItem updatedGroceryItem = groceryItemRepository.save(existingGroceryItem);
    return groceryItemMapper.groceryItemToGroceryItemDto(updatedGroceryItem);
  }
}
