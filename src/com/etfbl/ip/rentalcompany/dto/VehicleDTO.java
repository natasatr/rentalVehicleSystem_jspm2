package com.etfbl.ip.rentalcompany.dto;

import java.util.Objects;

public abstract class VehicleDTO {
	private Long id;
	private String model;
	private double purchasePrice;
	private String uniqueId;
	private boolean isRented;
	public VehicleDTO() {
		super();
	}
	public VehicleDTO(Long id, String model, double purchasePrice, String uniqueId) {
		super();
		this.id = id;
		this.model = model;
		this.purchasePrice = purchasePrice;
		this.uniqueId = uniqueId;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public double getPurchasePrice() {
		return purchasePrice;
	}
	public void setPurchasePrice(double purchasePrice) {
		this.purchasePrice = purchasePrice;
	}
	public String getUniqueId() {
		return uniqueId;
	}
	public void setUniqueId(String uniqueId) {
		this.uniqueId = uniqueId;
	}
	@Override
	public int hashCode() {
		return Objects.hash(model);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		VehicleDTO other = (VehicleDTO) obj;
		return Objects.equals(model, other.model);
	}
	public boolean isRented() {
		return isRented;
	}
	public void setRented(boolean isRented) {
		this.isRented = isRented;
	}
	
	

}
