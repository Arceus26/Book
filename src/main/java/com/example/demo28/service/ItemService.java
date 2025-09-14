package com.example.demo28.service;

import com.example.demo28.model.Item;
import com.example.demo28.model.User;
import com.example.demo28.repository.ItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public List<Item> findAllByUser(User user) {
        return itemRepository.findByUser(user);
    }

    @Transactional
    public void addItem(Item item) {
        itemRepository.saveAndFlush(item);
    }

    @Transactional
    public void deleteById(Long id) {
        itemRepository.deleteById(id);
    }

    public Item findById(Long id) {
        return itemRepository.findById(id).orElse(null);
    }


}
