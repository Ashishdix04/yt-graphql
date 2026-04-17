package com.yt.graphql.yt_graphql.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yt.graphql.yt_graphql.entities.Order;

@Service
public interface OrderService {

     //Creating User
    public Order createOrder(Order order);
    //Getting all orders
    public List<Order> getAllOrders();
    //Getting single order
    public Order getOrderById (int orderId);
    //Deleting order by Id
    public boolean deletrOrderById (int orderId);
    //Updating Order byID
    public Order updateOrder(int orderId, Order orderDetails);

}
