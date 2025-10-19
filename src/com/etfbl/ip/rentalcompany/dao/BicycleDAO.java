package com.etfbl.ip.rentalcompany.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.etfbl.ip.rentalcompany.dto.BicycleDTO;
import com.etfbl.ip.rentalcompany.dto.CarDTO;
import com.etfbl.ip.rentalcompany.util.ConnectionPool;

public class BicycleDAO {
	private static final ConnectionPool connectionPool = ConnectionPool.getConnectionPool();
    
    private static final String SELECT_ALL_BIKES = "SELECT v.id, v.model, v.purchase_price, v.unique_id, " +
            "eb.battery_range " +
            "FROM vehicle v " +
            "JOIN electric_bicycle eb ON v.id = eb.id " +
            "WHERE v.has_malfunction = 0";
    
    private static final String SELECT_BIKE_BY_ID = "SELECT v.id, v.model, v.purchase_price, v.unique_id, " +
            "eb.battery_range " +
            "FROM vehicle v " +
            "JOIN electric_bicycle eb ON v.id = eb.id " +
            "WHERE v.id = ? AND v.has_malfunction = 0";
    
    public static List<BicycleDTO> getAllBikes() {
        List<BicycleDTO> bikes = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = connectionPool.checkOut();
            preparedStatement = connection.prepareStatement(SELECT_ALL_BIKES);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                BicycleDTO bike = new BicycleDTO();
                bike.setId(rs.getLong("id"));
                bike.setModel(rs.getString("model"));
                bike.setPurchasePrice(rs.getDouble("purchase_price"));
                bike.setUniqueId(rs.getString("unique_id"));
                bike.setBattery_range(rs.getInt("battery_range"));

                bikes.add(bike);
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
        return bikes;
    }
    
    public static BicycleDTO getBikeById(int bikeId) {
    	System.out.println("usao u getbikebyid met");
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        BicycleDTO bike = null;

        try {
            connection = connectionPool.checkOut();
            preparedStatement = connection.prepareStatement(SELECT_BIKE_BY_ID);
            preparedStatement.setInt(1, bikeId);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
            	bike = new BicycleDTO();
            	bike.setId(rs.getLong("id"));
            	bike.setModel(rs.getString("model"));
            	bike.setPurchasePrice(rs.getDouble("purchase_price"));
            	bike.setUniqueId(rs.getString("unique_id"));
            	bike.setBattery_range(rs.getInt("battery_range"));
                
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
        return bike;
    }

}
