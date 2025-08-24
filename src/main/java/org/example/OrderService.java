package org.example;

import java.util.Optional;

public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }

    public String processOrder(Order order){
        int saveId = orderRepository.saveOrder(order);
        if (saveId > 0){
            return "Order processed successfully";
        }else {
            return "Order processing failed";
        }
    }

    public double calculateTotal(int id){
        Optional<Order> orderOpt = orderRepository.getOrderById(id);
        return orderOpt.map(Order::getTotalPrice).orElse((0.0));
    }
}
