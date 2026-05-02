package com.example.restaurant;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController 
{
    @Autowired
    private RestaurantService service;

   
    @PostMapping("/add")
    public Restaurant addRestaurant(@RequestBody Restaurant r) {
        return service.addRestaurant(r);
    }

    // GET
    @GetMapping("/all")
    public List<Restaurant> getAllRestaurants() {
        return service.getAllRestaurants();
    }
}