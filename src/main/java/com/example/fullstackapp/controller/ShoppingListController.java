package com.example.fullstackapp.controller;

import com.example.fullstackapp.entity.Item;
import com.example.fullstackapp.entity.ShoppingList;
import com.example.fullstackapp.entity.User;
import com.example.fullstackapp.service.ItemService;
import com.example.fullstackapp.service.ShoppingListService;
import com.example.fullstackapp.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Optional;

@Controller
@RequestMapping("/shoppinglists")
public class ShoppingListController {
    private final ShoppingListService shoppingListService;
    private final ItemService itemService;
    private final UserService userService;

    public ShoppingListController(ShoppingListService shoppingListService, ItemService itemService
            , UserService userService) {
        this.shoppingListService = shoppingListService;
        this.itemService = itemService;
        this.userService = userService;
    }

    @GetMapping
    public String listShoppingLists(Model model, Principal principal) {
        String email = principal.getName();
        User user = userService.findByEmail(email).orElse(null);
        model.addAttribute("lists", shoppingListService.findByUser(user));
        return "shoppinglists";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("list", new ShoppingList());
        return "createList";
    }

    @PostMapping("/create")
    public String createList(@ModelAttribute("list") ShoppingList list, Principal principal) {
        String email = principal.getName();
        User user = userService.findByEmail(email).orElse(null);
        list.setUser(user);
        shoppingListService.create(list);
        return "redirect:/shoppinglists";
    }

    @GetMapping("/view/{id}")
    public String viewList(@PathVariable Long id, Model model) {
        Optional<ShoppingList> optList = shoppingListService.findById(id);
        if (optList.isPresent()) {
            ShoppingList list = optList.get();
            model.addAttribute("list", list);
            model.addAttribute("newItem", new Item());
            return "viewList";
        }
        return "redirect:/shoppinglists";
    }

    @PostMapping("/view/{id}/addItem")
    public String addItem(@PathVariable Long id, @ModelAttribute("newItem") Item item) {
        item.setId(null);
        Optional<ShoppingList> optList = shoppingListService.findById(id);
        if (optList.isPresent()) {
            ShoppingList list = optList.get();
            item.setShoppingList(list);
            itemService.add(item);

        }
        return "redirect:/shoppinglists/view/" + id;
    }

    @GetMapping("/view/{listId}/editItem/{itemId}")
    public String editItemForm(@PathVariable long listId, @PathVariable Long itemId, Model model) {
        Optional<ShoppingList> optList = shoppingListService.findById(listId);
        if (optList.isPresent()) {
            ShoppingList list = optList.get();

            Optional<Item> optItem = itemService.findById(itemId);
            if (optItem.isPresent()) {
                model.addAttribute("list", list);
                model.addAttribute("item", optItem.get());
                return "editItem";
            }
        }
        return "redirect:/shoppinglists/view/" + listId;
    }

    @PostMapping("/view/{listId}/editItem/{itemId}")
    public String updateItem(@PathVariable Long listId, @PathVariable Long itemId,
                             @ModelAttribute("item") Item updatedItem) {
        Optional<Item> optItem = itemService.findById(itemId);
        if (optItem.isPresent()) {
            Item item = optItem.get();
            item.setName(updatedItem.getName());
            itemService.add(item);
        }
        return "redirect:/shoppinglists/view/" + listId;
    }


    @GetMapping("edit/{id}")
    public String editListForm(@PathVariable Long id, Model model) {
        Optional<ShoppingList> optList = shoppingListService.findById(id);
        if (optList.isPresent()) {
            model.addAttribute("list", optList.get());
            return "editList";
        }
        return "redirect:/shoppinglists";
    }

    @PostMapping("/edit/{id}")
    public String updateList(@PathVariable Long id, @ModelAttribute("list") ShoppingList updatedList) {
        Optional<ShoppingList> optList = shoppingListService.findById(id);
        if (optList.isPresent()) {
            ShoppingList existingList = optList.get();
            existingList.setTitle(updatedList.getTitle());
            shoppingListService.save(existingList);
        }
        return "redirect:/shoppinglists";
    }

    @GetMapping("/view/{listId}/deleteItem/{itemId}")
    public String deleteItem(@PathVariable Long listId, @PathVariable Long itemId) {
        Optional<ShoppingList> optList = shoppingListService.findById(listId);
        if (optList.isPresent()) {
            ShoppingList list = optList.get();
            list.getItems().removeIf(item -> item.getId().equals(itemId));
            shoppingListService.save(list);
        }
        return "redirect:/shoppinglists/view/" + listId;
    }

    @GetMapping("delete/{id}")
    public String deleteList(@PathVariable Long id){
        shoppingListService.delete(id);
        return "redirect:/shoppinglists";
    }
}
