package com.ines.restaurant.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.ines.restaurant.entities.Restaurant;
import com.ines.restaurant.entities.Specialite;

public interface RestaurantService {
	Restaurant saveRestaurant(Restaurant p);
	Restaurant updateRestaurant(Restaurant p);
	void deleteRestaurant(Restaurant p);
	void deleteRestaurantById(Long id);
	Restaurant getRestaurant(Long id);
	List<Restaurant> getAllRestaurant();
	Page<Restaurant> getAllRestaurantParPage(int page, int size);
	List<Restaurant> findByNomRestaurant(String nom);
	List<Restaurant> findByNomRestaurantContains(String nom);
	List<Restaurant> findByNomNote (String nom, Double note);
	List<Restaurant> findBySpecialite (Specialite specialite);
	List<Restaurant> findBySpecialiteIdSp(Long id);
	List<Restaurant> findByOrderByNomRestaurantAsc();
	List<Restaurant> trierRestaurantNomsNoteMoyenne();
	List<Specialite> getAllSpecialite();
}
