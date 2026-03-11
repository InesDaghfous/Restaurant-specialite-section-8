package com.ines.restaurant;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.ines.restaurant.entities.Restaurant;
import com.ines.restaurant.entities.Specialite;
import com.ines.restaurant.repos.RestaurantRepository;
import com.ines.restaurant.service.RestaurantService;

@SpringBootTest
class RestaurantsApplicationTests {

	@Autowired
	private RestaurantRepository restaurantRepository;
	@Autowired
	private RestaurantService restaurantService;
	@Test
	public void testCreateRestaurant() {
	Restaurant resto = new Restaurant("NineTen",2.6,new Date());
	restaurantRepository.save(resto);
	}
	@Test
	public void testFindRestaurant()
	{
	Restaurant r = restaurantRepository.findById(6L).get();
	System.out.println(r);
	}
	@Test
	public void testUpdateRestaurant()
	{
	Restaurant r = restaurantRepository.findById(1L).get();
	r.setNoteMoyenne(3.5);
	restaurantRepository.save(r);
	
	System.out.println(r);
	}
	@Test
	public void testDeleteRestaurant()
	{
		restaurantRepository.deleteById(1L);
	
	}
	@Test
	public void testFindAllRestaurant()
	{
		List<Restaurant> restos =restaurantRepository.findAll();
		
		for(Restaurant r:restos) {
			System.out.println(r);
		}
	
	}
	@Test
	public void testFindByNomRestaurantContains()
	{
	Page<Restaurant> prods = restaurantService.getAllRestaurantParPage(0,2);
	System.out.println(prods.getSize());
	System.out.println(prods.getTotalElements());
	System.out.println(prods.getTotalPages());
	prods.getContent().forEach(p -> {System.out.println(p.toString());
	 });
	
	}
	@Test
	public void testFindRestaurantByNom()
	{
	List<Restaurant> restos = restaurantRepository.findByNomRestaurant("Starbucks");
	for(Restaurant r:restos) {
		System.out.println(r);
	}
	}
	@Test
	public void testFindRestaurantByNomContains()
	{
	List<Restaurant> restos = restaurantRepository.findByNomRestaurantContains("S");
	for(Restaurant r:restos) {
		System.out.println(r);
	}
	}
	@Test
	public void testfindByNomPrix()
	{
	List<Restaurant> prods = restaurantRepository.findByNomNote("NineTen", 2.0);
	for (Restaurant p : prods)
	{
	System.out.println(p);
	}
	}
	@Test
	public void testfindBySpecialite()
	{
	Specialite spe = new Specialite();
	spe.setIdSp(1L);
	List<Restaurant> restos = restaurantRepository.findBySpecialite(spe);
	for (Restaurant p : restos)
	{
	System.out.println(p);
	}
	}
	@Test
	public void findBySpecialiteIdSp()
	{
	List<Restaurant> prods = restaurantRepository.findBySpecialiteIdSp(3L);
	for (Restaurant p : prods)
	{
	System.out.println(p);
	}
	 }
	@Test
	public void testfindByOrderByNomRestaurantAsc()
	{
	List<Restaurant> prods = 
	restaurantRepository.findByOrderByNomRestaurantAsc();
	for (Restaurant p : prods)
	{
	System.out.println(p);
	}
	}
	@Test
	public void trierRestaurantNomsNoteMoyenne()
	{
	List<Restaurant> prods = restaurantRepository.trierRestaurantNomsNoteMoyenne();
	for (Restaurant p : prods)
	{
	System.out.println(p);
	}
	}
	

}
