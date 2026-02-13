package com.example.restaurant.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.restaurant.entity.Restaurant;
import com.example.restaurant.service.RestaurantService;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService service;

    // CREATE
    @PostMapping
    public Restaurant createRestaurant(@RequestBody Restaurant restaurant) {
        return service.saveRestaurant(restaurant);
    }

    // READ ALL
    @GetMapping
    public List<Restaurant> getAllRestaurants() {
        return service.getAllRestaurants();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Restaurant getRestaurant(@PathVariable Long id) {
        return service.getRestaurantById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Restaurant updateRestaurant(@PathVariable Long id,
                                       @RequestBody Restaurant restaurant) {
        return service.updateRestaurant(id, restaurant);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteRestaurant(@PathVariable Long id) {
        return service.deleteRestaurant(id);
    }
}

