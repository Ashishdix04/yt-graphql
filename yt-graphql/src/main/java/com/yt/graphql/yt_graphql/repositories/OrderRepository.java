package com.yt.graphql.yt_graphql.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yt.graphql.yt_graphql.entities.Order;

public interface OrderRepository extends JpaRepository<Order , Integer> {

}
