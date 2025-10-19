package com.etfbl.ip.rentalcompany.beans;

import java.io.Serializable;

import com.etfbl.ip.rentalcompany.dto.ClientDTO;
import com.etfbl.ip.rentalcompany.service.ClientService;

public class ClientBean implements Serializable{
	
	 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ClientDTO client;
	 private boolean loggedIn;
	 private ClientService service = new ClientService();
	 
	 public boolean login(String username, String password) {
		 client = service.login(username, password);
		 loggedIn = client != null;
		 return loggedIn;
	 }

	public boolean register(ClientDTO client, String password) {
	    return service.register(client, password);
	}

	public boolean isLoggedIn() { return loggedIn; }
	public ClientDTO getClient() { return client; }
	
	 public boolean changePassword(String old, String newPass) {
		 if(client == null) {
			 return false;
		 }
		 return service.changePassword(client.getId(), old, newPass);
	 }
	 
	 public boolean deactivateAccount() {
		 if(client == null) {
			 return false;
		 }
		 boolean res = service.deactivateAccount(client.getId());
		 if(res) {
			 loggedIn = false;
			 client = null;
		 }
		 return res;
	 }

}
