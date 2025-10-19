package com.etfbl.ip.rentalcompany.dto;

import java.util.Date;
import java.util.Objects;

public class CarDTO extends VehicleDTO{
	private Date dateOfPurchase;
	private String description;
	
	public CarDTO() {
		super();
	}

	public CarDTO(Long id, String model, double purchasePrice, String uniqueId, Date dateOfPurchase, String description) {
		super(id, model, purchasePrice, uniqueId);
		this.dateOfPurchase = dateOfPurchase;
		this.description = description;
	}
	public Date getDateOfPurchase() {
		return dateOfPurchase;
	}

	public void setDateOfPurchase(Date dateOfPurchase) {
		this.dateOfPurchase = dateOfPurchase;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
