package com.crio.online_grocery.mappers;

import com.crio.online_grocery.dtos.GroceryItemDto;
import com.crio.online_grocery.dtos.GroceryItemPatchDto;
import com.crio.online_grocery.models.GroceryItem;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface GroceryItemMapper {
  GroceryItemMapper INSTANCE = Mappers.getMapper(GroceryItemMapper.class);

  GroceryItemDto groceryItemToGroceryItemDto(GroceryItem groceryItem);

  GroceryItem groceryItemDtoToGroceryItem(GroceryItemDto groceryItemDto);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  void updateGroceryItemFromDto(GroceryItemPatchDto groceryItemPatchDto, @MappingTarget GroceryItem groceryItem);
}
