package com.ines.restaurant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.ines.restaurant.entities.Restaurant;
import com.ines.restaurant.entities.Specialite;
import com.ines.restaurant.repos.RestaurantRepository;
import com.ines.restaurant.repos.SpecialiteRepository;
@Service
public class RestaurantServicelmp implements RestaurantService {
	@Autowired
	RestaurantRepository restaurantRepository;
	@Autowired
	SpecialiteRepository specialiteRepository;
	@Override
	public Restaurant saveRestaurant(Restaurant r) {
		return restaurantRepository.save(r);
		
	}

	@Override
	public Restaurant updateRestaurant(Restaurant r) {
		return restaurantRepository.save(r);
	}

	@Override
	public void deleteRestaurant(Restaurant r) {
		restaurantRepository.delete(r);
		
	}

	@Override
	public void deleteRestaurantById(Long id) {
		restaurantRepository.deleteById(id);
		
	}

	@Override
	public Restaurant getRestaurant(Long id) {
		return restaurantRepository.findById(id).get();
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		
		return restaurantRepository.findAll();
	}

	@Override
	public Page<Restaurant> getAllRestaurantParPage(int page, int size) {
		return restaurantRepository.findAll(PageRequest.of(page, size));
		
	}

	@Override
	public List<Restaurant> findByNomRestaurant(String nom) {
		
		return restaurantRepository.findByNomRestaurant(nom);
	}

	@Override
	public List<Restaurant> findByNomRestaurantContains(String nom) {
		
		return restaurantRepository.findByNomRestaurantContains(nom);
	}

	@Override
	public List<Restaurant> findByNomNote(String nom, Double note) {
		
		return restaurantRepository.findByNomNote(nom, note);
	}

	@Override
	public List<Restaurant> findBySpecialite(Specialite specialite) {
		
		return restaurantRepository.findBySpecialite(specialite);
	}

	@Override
	public List<Restaurant> findBySpecialiteIdSp(Long id) {
	
		return restaurantRepository.findBySpecialiteIdSp(id);
	}

	@Override
	public List<Restaurant> findByOrderByNomRestaurantAsc() {
		
		return restaurantRepository.findByOrderByNomRestaurantAsc();
	}

	@Override
	public List<Restaurant> trierRestaurantNomsNoteMoyenne() {
		
		return restaurantRepository.trierRestaurantNomsNoteMoyenne();
	}

	@Override
	public List<Specialite> getAllSpecialite() {
		return specialiteRepository.findAll();
	}
	

}
