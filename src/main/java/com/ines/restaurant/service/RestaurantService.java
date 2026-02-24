package com.ines.restaurant.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.ines.restaurant.entities.Restaurant;

public interface RestaurantService {
	Restaurant saveRestaurant(Restaurant p);
	Restaurant updateRestaurant(Restaurant p);
	void deleteRestaurant(Restaurant p);
	void deleteRestaurantById(Long id);
	Restaurant getRestaurant(Long id);
	List<Restaurant> getAllRestaurant();
	Page<Restaurant> getAllRestaurantParPage(int page, int size);
}
