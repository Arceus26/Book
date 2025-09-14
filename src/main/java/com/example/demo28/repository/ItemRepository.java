package com.example.demo28.repository;

import com.example.demo28.model.Item;
import com.example.demo28.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByUser(User user);
}
