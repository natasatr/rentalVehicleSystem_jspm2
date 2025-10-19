package com.etfbl.ip.rentalcompany.service;

import com.etfbl.ip.rentalcompany.dao.ClientDAO;
import com.etfbl.ip.rentalcompany.dto.ClientDTO;

public class ClientService {
	
	public ClientDTO login(String username, String password) {
		return ClientDAO.login(username, password);
	}
	
	public boolean register(ClientDTO client, String password) {
		return ClientDAO.register(client, password);
	}
	
	public boolean changePassword(Long userId, String oldPass, String newPass) {
		return ClientDAO.changePassword(userId, oldPass, newPass);
	}
	
	public boolean deactivateAccount(Long userId) {
		return ClientDAO.deactivateAccount(userId);
	}


}
