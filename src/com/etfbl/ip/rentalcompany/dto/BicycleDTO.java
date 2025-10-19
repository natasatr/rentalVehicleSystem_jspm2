package com.etfbl.ip.rentalcompany.dto;

public class BicycleDTO extends VehicleDTO{

	private Integer battery_range;
	
	public BicycleDTO() {}
	
	public BicycleDTO(Long id, String model, double purchasePrice, String uniqueId, Integer battery_range) {
		super(id, model, purchasePrice, uniqueId);
		this.battery_range = battery_range;
	}

	public Integer getBattery_range() {
		return battery_range;
	}

	public void setBattery_range(Integer battery_range) {
		this.battery_range = battery_range;
	}

}
