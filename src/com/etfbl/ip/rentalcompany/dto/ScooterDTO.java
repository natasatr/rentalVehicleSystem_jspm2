package com.etfbl.ip.rentalcompany.dto;

public class ScooterDTO extends VehicleDTO {

	private Integer maxSpeed;
	public ScooterDTO() {
		super();
	}
	public ScooterDTO(Long id, String model, double purchasePrice, String uniqueId, Integer maxSpeed) {
		super(id, model, purchasePrice, uniqueId);
		this.maxSpeed = maxSpeed;
	}
	public Integer getMaxSpeed() {
		return maxSpeed;
	}
	public void setMaxSpeed(Integer maxSpeed) {
		this.maxSpeed = maxSpeed;
	}
	
	
}
