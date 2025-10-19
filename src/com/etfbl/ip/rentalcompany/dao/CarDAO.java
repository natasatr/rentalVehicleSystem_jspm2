package com.etfbl.ip.rentalcompany.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.etfbl.ip.rentalcompany.dto.CarDTO;
import com.etfbl.ip.rentalcompany.util.ConnectionPool;

public class CarDAO {
	 private static final ConnectionPool connectionPool = ConnectionPool.getConnectionPool();
	    
	 private static final String SELECT_ALL_CARS = "SELECT v.id, v.model, v.purchase_price, v.unique_id, " +
	            "ec.date_of_purchase, ec.description " +
	            "FROM vehicle v " +
	            "JOIN electric_car ec ON v.id = ec.id " +
	            "WHERE v.has_malfunction = 0 and v.is_rented=0";
	    
	 private static final String SELECT_CAR_BY_ID = "SELECT v.id, v.model, v.purchase_price, v.unique_id, " +
	            "ec.date_of_purchase, ec.description " +
	            "FROM vehicle v " +
	            "JOIN electric_car ec ON v.id = ec.id " +
	            "WHERE v.id = ? AND v.has_malfunction = 0";
	    
	 public static List<CarDTO> getAllCars() {
		 
	      List<CarDTO> cars = new ArrayList<>();
	      Connection connection = null;
	      PreparedStatement preparedStatement = null;
	      ResultSet rs = null;

	      try {
	          connection = connectionPool.checkOut();
	          preparedStatement = connection.prepareStatement(SELECT_ALL_CARS);
	          rs = preparedStatement.executeQuery();

	          while (rs.next()) {
	                CarDTO car = new CarDTO();
	                car.setId(rs.getLong("id"));
	                car.setModel(rs.getString("model"));
	                car.setPurchasePrice(rs.getDouble("purchase_price"));
	                car.setUniqueId(rs.getString("unique_id"));
	                car.setDateOfPurchase(rs.getDate("date_of_purchase"));
	                car.setDescription(rs.getString("description"));

	                cars.add(car);
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        } finally {
	            if (rs != null) {
	                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
	            }
	            if (preparedStatement != null) {
	                try { preparedStatement.close(); } catch (SQLException e) { e.printStackTrace(); }
	            }
	            if (connection != null) {
	                connectionPool.checkIn(connection);
	            }
	        }
	        return cars;
	    }
	    
	    public static CarDTO getCarById(int carId) {
	    	System.out.println("usao u getcarbyid met");
	        Connection connection = null;
	        PreparedStatement preparedStatement = null;
	        ResultSet rs = null;
	        CarDTO car = null;

	        try {
	            connection = connectionPool.checkOut();
	            preparedStatement = connection.prepareStatement(SELECT_CAR_BY_ID);
	            preparedStatement.setInt(1, carId);
	            rs = preparedStatement.executeQuery();

	            if (rs.next()) {
	                car = new CarDTO();
	                car.setId(rs.getLong("id"));
	                car.setModel(rs.getString("model"));
	                car.setPurchasePrice(rs.getDouble("purchase_price"));
	                car.setUniqueId(rs.getString("unique_id"));
	                car.setDateOfPurchase(rs.getDate("date_of_purchase"));
	                car.setDescription(rs.getString("description"));
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        } finally {
	            if (rs != null) {
	                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
	            }
	            if (preparedStatement != null) {
	                try { preparedStatement.close(); } catch (SQLException e) { e.printStackTrace(); }
	            }
	            if (connection != null) {
	                connectionPool.checkIn(connection);
	            }
	        }
	        return car;
	    }
}
