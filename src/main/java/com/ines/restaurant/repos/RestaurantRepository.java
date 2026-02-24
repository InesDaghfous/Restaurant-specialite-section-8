package com.ines.restaurant.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ines.restaurant.entities.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
	

}
