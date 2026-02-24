package com.ines.restaurant.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.ines.restaurant.entities.Restaurant;
import com.ines.restaurant.service.RestaurantService;

@Controller
public class RestaurantController {
	@Autowired
	RestaurantService restaurantService;

	@RequestMapping("/listeRestaurant")
	public String listeRestaurant(ModelMap modelMap,
			@RequestParam (name="page",defaultValue = "0") int page,
			@RequestParam (name="size", defaultValue = "2") int size) {
		{
			Page<Restaurant> prods = restaurantService.getAllRestaurantParPage(page, size);
		
		modelMap.addAttribute("restaurant", prods);
		 modelMap.addAttribute("pages", new int[prods.getTotalPages()]);
		modelMap.addAttribute("currentPage", page);
		modelMap.addAttribute("size", size);
		return "listeRestaurant";
		}
	}

	@RequestMapping("/showCreate")
	public String showCreate() {
		return "createRestaurant";
	}

	@RequestMapping("/saveRestaurant")
	public String saveRestaurant(@ModelAttribute("restaurant") Restaurant restaurant, @RequestParam("date") String date,
			ModelMap modelMap) throws ParseException {
//conversion de la date 
		SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
		Date dateCreation = dateformat.parse(String.valueOf(date));
		restaurant.setDateOuverture(dateCreation);

		Restaurant saveProduit = restaurantService.saveRestaurant(restaurant);
		String msg = "restaurant enregistré avec Id " + saveProduit.getIdRestaurant();
		modelMap.addAttribute("msg", msg);
		return "createRestaurant";
	}

	@RequestMapping("/supprimerRestaurant")
	public String supprimerRestaurant(@RequestParam("id") Long id, ModelMap modelMap,@RequestParam (name="page",defaultValue = "0") int page,
			@RequestParam (name="size", defaultValue = "2") int size) {
		restaurantService.deleteRestaurantById(id);
		Page<Restaurant> prods = restaurantService.getAllRestaurantParPage(page,size);
		modelMap.addAttribute("restaurant", prods);
		modelMap.addAttribute("pages", new int[prods.getTotalPages()]);
		modelMap.addAttribute("currentPage", page);
		modelMap.addAttribute("size", size);
		return "listeRestaurant";
	}

	@RequestMapping("/modifierRestaurant")
	public String editerProduit(@RequestParam("id") Long id, ModelMap modelMap) {
		Restaurant p = restaurantService.getRestaurant(id);
		modelMap.addAttribute("restaurant", p);
		return "editerRestaurant";
	}

	@RequestMapping("/updateRestaurant")
	public String updateRestaurant(@ModelAttribute("restaurant") Restaurant restaurant, @RequestParam("date") String date,
			ModelMap modelMap) throws ParseException {
//conversion de la date 
		SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
		Date dateCreation = dateformat.parse(String.valueOf(date));
		restaurant.setDateOuverture(dateCreation);

		restaurantService.updateRestaurant(restaurant);
		List<Restaurant> restos = restaurantService.getAllRestaurant();
		modelMap.addAttribute("Restaurant", restos);
		return "listeRestaurant";
	}
}