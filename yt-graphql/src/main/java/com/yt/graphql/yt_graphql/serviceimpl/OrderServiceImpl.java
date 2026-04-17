package com.yt.graphql.yt_graphql.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yt.graphql.yt_graphql.entities.Order;
import com.yt.graphql.yt_graphql.helper.Exceptionhelper;
import com.yt.graphql.yt_graphql.repositories.OrderRepository;
import com.yt.graphql.yt_graphql.services.OrderService;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(int orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(Exceptionhelper::throwResourceNotFoundException);
        return order;
        
    }

    @Override
    public boolean deletrOrderById(int orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(Exceptionhelper::throwResourceNotFoundException);
        orderRepository.delete(order);
        return true;
        
    }

    @Override
    public Order updateOrder(int orderId, Order orderDetails) {
        Optional<Order> optionalorders = orderRepository.findById(orderId);
        if(optionalorders.isPresent()){
            Order order = optionalorders.get();
            order.setOrderDetails(orderDetails.getOrderDetails());
            order.setAddress((orderDetails.getAddress()));
            order.setPrice(orderDetails.getPrice());
            return orderRepository.save(order);
        }else {
            throw new RuntimeException("Order not found with the mentioned ID"+orderId);
        }
        
    }

}
