package com.ines.restaurant;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.ines.restaurant.entities.Restaurant;
import com.ines.restaurant.service.RestaurantService;

@SpringBootApplication
public class RestaurantsApplication implements CommandLineRunner {
	   @Autowired
       RestaurantService restaurantService;
	public static void main(String[] args) {
		SpringApplication.run(RestaurantsApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		restaurantService.saveRestaurant(new Restaurant("Burger King",4.00,new Date()));
		restaurantService.saveRestaurant(new Restaurant("Starbucks",3.00,new Date()));
		restaurantService.saveRestaurant(new Restaurant("Domino’s Pizza",5.00,new Date()));
	}

}
