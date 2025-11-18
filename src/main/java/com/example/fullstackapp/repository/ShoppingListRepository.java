package com.example.fullstackapp.repository;

import com.example.fullstackapp.entity.ShoppingList;
import com.example.fullstackapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ShoppingListRepository extends JpaRepository<ShoppingList,Long>{
    List<ShoppingList>findByUser(User user);
}