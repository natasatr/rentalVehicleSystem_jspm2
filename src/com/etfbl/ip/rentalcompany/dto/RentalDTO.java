package com.etfbl.ip.rentalcompany.dto;

import java.util.Date;
import java.util.Random;

public class RentalDTO {
	private Long id;   
	private Long clientId;
    private Long vehicleId;
    private Date rentalDate;
    private Integer rideDuration;
    private LocationDTO startLocation;
    private LocationDTO endLocation;
    private String vehicleType;
    private String vehicleUniqueId;
    

    public RentalDTO() {}

    public RentalDTO(Long id, Long vehicleId, Long clientId, Date rentalDate, Integer rideDuration, LocationDTO startLocation, LocationDTO endLocation) {
        this.id = id;
        this.clientId = clientId;
        this.vehicleId = vehicleId;
        this.rentalDate = rentalDate;
        this.rideDuration = rideDuration;
        this.startLocation = startLocation;
        this.endLocation = endLocation;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}


	public Long getClientId() {
		return clientId;
	}

	public Date getRentalDate() {
		return rentalDate;
	}

	public void setRentalDate(Date rentalDate) {
		this.rentalDate = rentalDate;
	}

	

	public String getVehicleUniqueId() {
		return vehicleUniqueId;
	}

	public void setVehicleUniqueId(String vehicleUniqueId) {
		this.vehicleUniqueId = vehicleUniqueId;
	}

	public Integer getRideDuration() {
		return rideDuration;
	}

	public void setRideDuration(Integer rideDuration) {
		this.rideDuration = rideDuration;
	}

	public LocationDTO getStartLocation() {
		return startLocation;
	}

	public void setStartLocation(LocationDTO startLocation) {
		this.startLocation = startLocation;
	}

	public LocationDTO getEndLocation() {
		return endLocation;
	}

	
	public void setEndLocation(LocationDTO endLocation) {
		this.endLocation = endLocation;
	}

	
	public Long getVehicleId() {
		return vehicleId;
	}


	public void setClientId(Long carId) {
		this.clientId = carId;
	}

	public void setVehicleId(Long vehicleId) {
		this.vehicleId = vehicleId;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
   

}
