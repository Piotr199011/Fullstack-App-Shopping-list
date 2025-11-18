package com.example.fullstackapp.service;

import com.example.fullstackapp.entity.ShoppingList;
import com.example.fullstackapp.entity.User;
import com.example.fullstackapp.repository.ShoppingListRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShoppingListService {
    private final ShoppingListRepository shoppingListRepository;

    public ShoppingListService(ShoppingListRepository shoppingListRepository) {
        this.shoppingListRepository = shoppingListRepository;
    }

    public ShoppingList create(ShoppingList list) {
        return shoppingListRepository.save(list);
    }

    public List<ShoppingList> findByUser(User user) {
        return shoppingListRepository.findByUser(user);
    }

    public Optional<ShoppingList> findById(Long id) {
        return shoppingListRepository.findById(id);

    }

    public void delete(Long id) {
        shoppingListRepository.deleteById(id);
    }

    public ShoppingList save(ShoppingList list) {
        return shoppingListRepository.save(list);
    }

}

