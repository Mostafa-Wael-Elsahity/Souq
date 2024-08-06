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

    public void updateOrder(Long id, @Valid OrderDto order) {
        Order orderToUpdate = orderRepository.findById(id).orElseThrow(() -> new IllegalStateException("Order with id " + id + " does not exist"));
        orderToUpdate.setStatus(order.getStatus());
        orderToUpdate.setOrderDate(order.getOrderDate());
        orderToUpdate.setQuantity(order.getQuantity());
        orderToUpdate.setPaymentMethod(order.getPaymentMethod());
        orderToUpdate.setTotalPrice(order.getTotalPrice());
        orderRepository.save(orderToUpdate);
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new IllegalStateException("Order with id " + id + " does not exist"));
    }

    public Iterable<Order> getOrders() {
        return orderRepository.findAll();
    }

    public void addOrder(Order order) {
        orderRepository.save(order);
    }

    public void deleteAllOrders() {
        orderRepository.deleteAll();
    }

    public List<Order> findAllByStatus(OrderStatus status) {
        return orderRepository.findAllByStatus(status);
    }

    public List<Order> findAllByUserId(Long userId) {
        return orderRepository.findAllByUserId(userId);
    }

    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll().stream().map(OrderMapper.INSTANCE::toDto).toList();
    }

    public OrderDto getOrderById(Long id) {
        return OrderMapper.INSTANCE.toDto(orderRepository.findById(id).orElseThrow(() -> new IllegalStateException("Order with id " + id + " does not exist")));
    }

    public OrderDto createOrder(OrderDto orderDto) {
        Order order = OrderMapper.INSTANCE.toEntity(orderDto);
        return OrderMapper.INSTANCE.toDto(orderRepository.save(order));
    }
}