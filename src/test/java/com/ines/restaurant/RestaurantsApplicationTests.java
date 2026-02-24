package com.ines.restaurant;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.ines.restaurant.entities.Restaurant;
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
	Restaurant r = restaurantRepository.findById(1L).get();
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
	/*ou bien
	for (Produit p : prods.getContent())
	{
	System.out.println(p);
	} */
	}

}
