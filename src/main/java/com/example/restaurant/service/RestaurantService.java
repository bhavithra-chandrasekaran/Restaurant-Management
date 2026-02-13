package com.example.restaurant.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.restaurant.entity.Restaurant;
import com.example.restaurant.repository.RestaurantRepository;

import java.util.List;
import java.util.Optional;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository repository;

    // CREATE
    public Restaurant saveRestaurant(Restaurant restaurant) {
        return repository.save(restaurant);
    }

    // READ ALL
    public List<Restaurant> getAllRestaurants() {
        return repository.findAll();
    }

    // READ BY ID
    public Restaurant getRestaurantById(Long id) {
        Optional<Restaurant> restaurant = repository.findById(id);
        return restaurant.orElse(null);
    }

    // UPDATE
    public Restaurant updateRestaurant(Long id, Restaurant updatedRestaurant) {
        Restaurant existing = getRestaurantById(id);

        if (existing != null) {
            existing.setName(updatedRestaurant.getName());
            existing.setLocation(updatedRestaurant.getLocation());
            existing.setCuisineType(updatedRestaurant.getCuisineType());
            existing.setRating(updatedRestaurant.getRating());
            return repository.save(existing);
        }

        return null;
    }

    // DELETE
    public String deleteRestaurant(Long id) {
        repository.deleteById(id);
        return "Restaurant deleted successfully!";
    }
}

