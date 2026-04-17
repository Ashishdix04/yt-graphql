package com.yt.graphql.yt_graphql.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.yt.graphql.yt_graphql.entities.Order;
import com.yt.graphql.yt_graphql.entities.User;
import com.yt.graphql.yt_graphql.services.OrderService;
import com.yt.graphql.yt_graphql.services.UserService;

@Controller
public class OrderController {

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    //Create Order
    @MutationMapping
    public Order createOrder(@Argument String orderDetails, @Argument String address, @Argument float price, @Argument int userId){
        Order order = new Order();
        order.setOrderDetails(orderDetails);
        order.setAddress(address);
        order.setPrice(price);
        User user = userService.getUserById(userId);
        order.setUser(user);
        Order saveOrder = orderService.createOrder(order);
        return saveOrder;
    }

    @QueryMapping(name = "getAllOrders")
    public List<Order> getAllOrders(){
        return orderService.getAllOrders();
    }

    @QueryMapping
    public Order getOrderById(@Argument int orderId){
        return orderService.getOrderById(orderId);
    }

     @MutationMapping
    public Order updateOrder(@Argument int orderId, @Argument String orderDetails, @Argument String address, @Argument float price){
        Order order = orderService.getOrderById(orderId);
        order.setOrderDetails(orderDetails);
        order.setAddress(address);
        order.setPrice(price);
        return orderService.updateOrder(orderId,order);
    }

    @MutationMapping(name ="deleteOrder")
    public boolean deleteOrder(@Argument int orderId){
        orderService.deletrOrderById(orderId);
        return true;
    }



}
