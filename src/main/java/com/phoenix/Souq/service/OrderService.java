package com.phoenix.Souq.service;

import com.phoenix.Souq.dto.OrderDto;
import com.phoenix.Souq.entity.Order;
import com.phoenix.Souq.entity.OrderStatus;
import com.phoenix.Souq.mapper.OrderMapper;
import com.phoenix.Souq.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.validation.Valid;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    public void updateOrder(Long id, @Valid OrderDto orderDto) {
        Order order = OrderMapper.INSTANCE.toEntity(orderDto);
        order.setId(id);
        orderRepository.save(order);
    }

    public OrderDto getOrder(Long id) {
        return OrderMapper.INSTANCE.toDto(orderRepository.findById(id).orElseThrow(() -> new IllegalStateException("Order with id " + id + " does not exist")));
    }

    public void deleteAllOrders() {
        orderRepository.deleteAll();
    }

    public List<OrderDto> findAllByStatus(OrderStatus status) {
        return OrderMapper.INSTANCE.toDtoList(orderRepository.findAllByStatus(status));
    }

    public List<OrderDto> getAllOrders() {
        return OrderMapper.INSTANCE.toDtoList(orderRepository.findAll());
    }

    public OrderDto getOrderById(Long id) {
        return OrderMapper.INSTANCE.toDto(orderRepository.findById(id).orElseThrow(() -> new IllegalStateException("Order with id " + id + " does not exist")));
    }

    public OrderDto createOrder(OrderDto orderDto) {
        System.out.println("OrderDto = " + orderDto); // Debug statement
        Order order = OrderMapper.INSTANCE.toEntity(orderDto);
        System.out.println("Order = " + order); // Debug statement
        return OrderMapper.INSTANCE.toDto(orderRepository.save(order));
    }
}