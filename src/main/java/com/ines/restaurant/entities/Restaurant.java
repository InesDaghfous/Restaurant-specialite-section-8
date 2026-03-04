package com.ines.restaurant.entities;

import java.util.Date;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Entity
public class Restaurant {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idRestaurant;
	private String nomRestaurant;
	private Double noteMoyenne;
	private Date dateOuverture;
	@ManyToOne
	private Specialite specialite;
	public Long getIdRestaurant() {
		return idRestaurant;
	}
	public void setIdRestaurant(Long idRestaurant) {
		this.idRestaurant = idRestaurant;
	}
	public String getNomRestaurant() {
		return nomRestaurant;
	}
	public void setNomRestaurant(String nomRestaurant) {
		this.nomRestaurant = nomRestaurant;
	}
	public Double getNoteMoyenne() {
		return noteMoyenne;
	}
	public void setNoteMoyenne(Double noteMoyenne) {
		this.noteMoyenne = noteMoyenne;
	}
	public Date getDateOuverture() {
		return dateOuverture;
	}
	public void setDateOuverture(Date dateOuverture) {
		this.dateOuverture = dateOuverture;
	}
	public Restaurant() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Restaurant(String nomRestaurant, Double prixResto, Date dateOuverture) {
		super();
		this.nomRestaurant = nomRestaurant;
		this.noteMoyenne = prixResto;
		this.dateOuverture = dateOuverture;
	}
	@Override
	public String toString() {
		return "Restaurant [idRestaurant=" + idRestaurant + ", nomRestaurant=" + nomRestaurant +",noteMoyenne="
				+ noteMoyenne + ", dateOuverture=" + dateOuverture + "]";
	}
	public Specialite getSpecialite() {
		return specialite;
	}
	public void setSpecialite(Specialite specialite) {
		this.specialite = specialite;
	}
	
	

}
