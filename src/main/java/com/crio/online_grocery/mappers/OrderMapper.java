package com.crio.online_grocery.mappers;

import com.crio.online_grocery.dtos.OrderDto;
import com.crio.online_grocery.models.GroceryItem;
import com.crio.online_grocery.models.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface OrderMapper {
  OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);

  @Mapping(source = "customer.id", target = "customerId")
  @Mapping(source = "groceryItems", target = "groceryItemIds")
  OrderDto orderToOrderDto(Order order);

  @Mapping(source = "customerId", target = "customer.id")
  Order orderDtoToOrder(OrderDto orderDto);

  default List<Long> map(List<GroceryItem> value) {
    return value.stream().map(GroceryItem::getId).collect(Collectors.toList());
  }

}
