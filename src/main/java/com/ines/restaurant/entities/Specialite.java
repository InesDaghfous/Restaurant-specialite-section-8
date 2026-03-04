package com.ines.restaurant.entities;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data

@AllArgsConstructor
@Entity
public class Specialite {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idSp;
	
	private String nomSp;
	private String descriptionSp;
	@OneToMany(mappedBy="specialite")
	private List<Restaurant> restaurants;
	public long getIdSp() {
		return idSp;
	}
	public void setIdSp(long idSp) {
		this.idSp = idSp;
	}
	public String getNomSp() {
		return nomSp;
	}
	public void setNomSp(String nomSp) {
		this.nomSp = nomSp;
	}
	public String getDescriptionSp() {
		return descriptionSp;
	}
	public void setDescriptionSp(String descriptionSp) {
		this.descriptionSp = descriptionSp;
	}
	public Specialite() {
		super();
		// TODO Auto-generated constructor stub
	}
	public List<Restaurant> getRestaurants() {
		return restaurants;
	}
	public void setRestaurants(List<Restaurant> restaurants) {
		this.restaurants = restaurants;
	}
}
