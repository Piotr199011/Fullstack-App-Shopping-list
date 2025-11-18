package com.example.fullstackapp.repository;

import com.example.fullstackapp.entity.Item;
import com.example.fullstackapp.entity.ShoppingList;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long>{
    List<Item>findByShoppingList(ShoppingList shoppingList);
}