package com.example.fullstackapp.service;

// Klasy encji i repozytorium wykorzystywane w serwisie.

import com.example.fullstackapp.entity.Item;
import com.example.fullstackapp.entity.ShoppingList;
import com.example.fullstackapp.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {
    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public Item add(Item item) {
        return itemRepository.save(item);
    }
    public List<Item>findByShoppingListId(Long shoppingListId){
        return itemRepository.findByShoppingList(new ShoppingList(){{
            setId(shoppingListId);
        }});
    }
    public Optional<Item>findById(Long id){
        return itemRepository.findById(id);
    }
    public void delete(Long id){
        itemRepository.deleteById(id);
    }
}