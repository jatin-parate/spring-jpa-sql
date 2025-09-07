package com.crio.online_grocery.services;

import com.crio.online_grocery.dtos.OrderDto;
import com.crio.online_grocery.exchanges.ResourceNotFoundException;
import com.crio.online_grocery.mappers.OrderMapper;
import com.crio.online_grocery.models.Customer;
import com.crio.online_grocery.models.GroceryItem;
import com.crio.online_grocery.models.Order;
import com.crio.online_grocery.repositories.CustomerRepository;
import com.crio.online_grocery.repositories.GroceryItemRepository;
import com.crio.online_grocery.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
  @Autowired
  private OrderRepository orderRepository;

  @Autowired
  private CustomerRepository customerRepository;

  @Autowired
  private GroceryItemRepository groceryItemRepository;

  @Autowired
  private OrderMapper orderMapper;

  public List<OrderDto> getAllOrders() {
    return orderRepository.findAll().stream()
        .map(orderMapper::orderToOrderDto)
        .collect(Collectors.toList());
  }

  public OrderDto getOrderById(Long id) {
    Order order = orderRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    return orderMapper.orderToOrderDto(order);
  }

  public OrderDto createOrder(OrderDto orderDto) {
    Customer customer = customerRepository.findById(orderDto.getCustomerId())
        .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + orderDto.getCustomerId()));

    List<GroceryItem> groceryItems = orderDto.getGroceryItemIds().stream()
        .map(itemId -> groceryItemRepository.findById(itemId)
            .orElseThrow(() -> new ResourceNotFoundException("Grocery item not found with id: " + itemId)))
        .collect(Collectors.toList()).reversed();

    Order order = new Order();
    order.setCustomer(customer);
    order.setGroceryItems(groceryItems);
    order.setOrderDate(orderDto.getOrderDate());
    order.setTotalPrice(calculateTotalPrice(groceryItems));

    Order savedOrder = orderRepository.save(order);
    return orderMapper.orderToOrderDto(savedOrder);
  }

  public void deleteOrder(Long id) {
    if (!orderRepository.existsById(id)) {
      throw new ResourceNotFoundException("Order not found with id: " + id);
    }
    orderRepository.deleteById(id);
  }

  private double calculateTotalPrice(List<GroceryItem> groceryItems) {
    return groceryItems.stream().mapToDouble(GroceryItem::getPrice).sum();
  }
}
