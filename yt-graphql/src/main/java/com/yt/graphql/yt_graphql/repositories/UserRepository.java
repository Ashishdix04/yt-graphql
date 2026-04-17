package com.yt.graphql.yt_graphql.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yt.graphql.yt_graphql.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User , Integer> {

}
