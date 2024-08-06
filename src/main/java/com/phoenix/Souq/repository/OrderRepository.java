package com.phoenix.Souq.repository;

import com.phoenix.Souq.entity.Order;
import com.phoenix.Souq.entity.OrderStatus;
import com.phoenix.Souq.entity.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findAllByStatus(OrderStatus status);

    List<Order> findAllByUserId(Long userId);

    Order findByStatus(OrderStatus status);

    List<Order> findAllByStatusAndQuantityGreaterThanEqual(OrderStatus status, Integer quantity);

    List<Order> findAllByStatusAndTotalPriceGreaterThanEqual(OrderStatus status, Double totalPrice);

    List<Order> findAllByStatusAndPaymentMethod(OrderStatus status, PaymentMethod paymentMethod);

    List<Order> findAllByStatusAndPaymentMethodAndQuantityGreaterThanEqual(OrderStatus status, PaymentMethod paymentMethod, Integer quantity);

    List<Order> findAllByStatusAndPaymentMethodAndTotalPriceGreaterThanEqual(OrderStatus status, PaymentMethod paymentMethod, Double totalPrice);

    List<Order> findAllByStatusAndQuantityGreaterThanEqualAndTotalPriceGreaterThanEqual(OrderStatus status, Integer quantity, Double totalPrice);

    List<Order> findAllByStatusAndPaymentMethodAndQuantityGreaterThanEqualAndTotalPriceGreaterThanEqual(OrderStatus status, PaymentMethod paymentMethod, Integer quantity, Double totalPrice);

}

