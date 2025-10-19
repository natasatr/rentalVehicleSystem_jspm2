package com.etfbl.ip.rentalcompany.dto;

import com.etfbl.ip.rentalcompany.enums.Role;

public class ClientDTO extends UserDTO {
	
	 private String email;
	 private String phoneNumber;
	 private String personalId;
	 private String driverLicense;
	 private String image;
	 private Boolean blocked;
	 
	 public ClientDTO() {}

	public ClientDTO(Long id, String firstName, String lastName, String username, String  role, String email, String phoneNumber, String driverLicense,String personalId, String image, Boolean blocked) {
		super(id, firstName, lastName, username, role);
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.personalId = personalId;
		this.driverLicense = driverLicense;
		this.image = image;
		this.blocked = blocked;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getPersonalId() {
		return personalId;
	}

	public void setPersonalId(String personalId) {
		this.personalId = personalId;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public Boolean getBlocked() {
		return blocked;
	}

	public void setBlocked(Boolean blocked) {
		this.blocked = blocked;
	}

	public String getDriverLicense() {
		return driverLicense;
	}

	public void setDriverLicense(String driverLicense) {
		this.driverLicense = driverLicense;
	}
}
