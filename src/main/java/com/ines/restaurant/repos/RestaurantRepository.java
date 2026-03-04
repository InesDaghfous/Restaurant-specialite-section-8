package com.ines.restaurant.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ines.restaurant.entities.Restaurant;
import com.ines.restaurant.entities.Specialite;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
	List<Restaurant > findByNomRestaurant(String nom);
	List<Restaurant > findByNomRestaurantContains(String nom);
	
	/*@Query("select r from Restaurant r where r.nomRestaurant like %?1 and r.noteMoyenne > ?2")
	List<Restaurant> findByNomNote (String nom, Double note);*/
	@Query("select r from Restaurant r where r.nomRestaurant like %:nom and r.noteMoyenne > :note")
    List<Restaurant> findByNomNote (@Param("nom") String nom,@Param("note") Double note);
	@Query("select r from Restaurant r where r.specialite = ?1")
	List<Restaurant> findBySpecialite (Specialite specialite);
	
	List<Restaurant> findBySpecialiteIdSp(Long id);
	List<Restaurant> findByOrderByNomRestaurantAsc();
	
	@Query("select r from Restaurant r order by r.nomRestaurant ASC, r.noteMoyenne DESC")
	List<Restaurant> trierRestaurantNomsNoteMoyenne ();
}
