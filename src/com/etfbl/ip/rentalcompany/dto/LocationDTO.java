package com.etfbl.ip.rentalcompany.dto;

public class LocationDTO {
	
	private int id;
    private String name;
    private double positionX;
    private double positionY;
    
	public LocationDTO() {
		super();
	}

	public LocationDTO(int id, String name, double positionX, double positionY) {
		super();
		this.id = id;
		this.name = name;
		this.positionX = positionX;
		this.positionY = positionY;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPositionX() {
		return positionX;
	}

	public void setPositionX(double positionX) {
		this.positionX = positionX;
	}

	public double getPositionY() {
		return positionY;
	}

	public void setPositionY(double positionY) {
		this.positionY = positionY;
	}


}
