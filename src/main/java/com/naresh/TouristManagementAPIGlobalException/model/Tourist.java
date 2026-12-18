package com.naresh.TouristManagementAPIGlobalException.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tourist {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	private String name;
	private String city;
	private String packageType;
	private Double budget;
	public Integer getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getCity() {
		return city;
	}
	public String getPackageType() {
		return packageType;
	}
	public Double getBudget() {
		return budget;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public void setPackageType(String packageType) {
		this.packageType = packageType;
	}
	public void setBudget(Double budget) {
		this.budget = budget;
	}
	public Tourist(String name, String city, String packageType, Double budget) {
		super();
		this.name = name;
		this.city = city;
		this.packageType = packageType;
		this.budget = budget;
	}
	public Tourist() {
		super();
	}
	@Override
	public String toString() {
		return "Tourist [id=" + id + ", name=" + name + ", city=" + city + ", packageType=" + packageType + ", budget="
				+ budget + "]";
	}
	
	
}

