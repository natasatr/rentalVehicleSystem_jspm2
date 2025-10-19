package com.etfbl.ip.rentalcompany.service;

import java.util.List;

import com.etfbl.ip.rentalcompany.dao.CarDAO;
import com.etfbl.ip.rentalcompany.dto.CarDTO;

public class VehicleService {
	
	public List<CarDTO> getAllCars() {
		return CarDAO.getAllCars();
	}

}
