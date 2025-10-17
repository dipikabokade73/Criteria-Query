package com.example.criteria.controller;

import com.example.criteria.entity.Item;
import com.example.criteria.repository.ItemRepository;
import com.example.criteria.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private ItemService itemService;

    // Add items
    @PostMapping
    public Item addItem(@RequestBody Item item) {
        return itemRepository.save(item);
    }

    // Get all items
    @GetMapping
    public List<Item> getAll() {
        return itemService.getAllItems();
    }

    // Price greater than
    @GetMapping("/priceGreaterThan/{price}")
    public List<Item> priceGreaterThan(@PathVariable int price) {
        return itemService.getItemsPriceGreaterThan(price);
    }

    // Name contains
    @GetMapping("/nameContains/{keyword}")
    public List<Item> nameContains(@PathVariable String keyword) {
        return itemService.getItemsByNameContains(keyword);
    }

    // Price between
    @GetMapping("/priceBetween")
    public List<Item> priceBetween(@RequestParam int min, @RequestParam int max) {
        return itemService.getItemsByPriceRange(min, max);
    }

    // Combined conditions
    @GetMapping("/search")
    public List<Item> search(@RequestParam String keyword, @RequestParam int minPrice) {
        return itemService.getItemsByNameAndPrice(keyword, minPrice);
    }
}
