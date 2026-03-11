package com.ines.restaurant.entities;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
@Entity
public class Restaurant {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idRestaurant;
	@NotNull
	@Size (min = 4,max = 15)
	private String nomRestaurant;
	@Min(value = 1)
	 @Max(value = 10)
	private Double noteMoyenne;
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@PastOrPresent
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
	public Restaurant(String nomRestaurant, Double noteMoyenne, Date dateOuverture) {
		super();
		this.nomRestaurant = nomRestaurant;
		this.noteMoyenne = noteMoyenne;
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
