package com.etfbl.ip.rentalcompany.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.etfbl.ip.rentalcompany.dto.CarDTO;
import com.etfbl.ip.rentalcompany.dto.ScooterDTO;
import com.etfbl.ip.rentalcompany.util.ConnectionPool;

public class ScooterDAO {
	private static final ConnectionPool connectionPool = ConnectionPool.getConnectionPool();
    
    private static final String SELECT_ALL_SCOOTERS = "SELECT v.id, v.model, v.purchase_price, v.unique_id, " +
            "es.max_speed " +
            "FROM vehicle v " +
            "JOIN electric_scooter es ON v.id = es.id " +
            "WHERE v.has_malfunction = 0";
    
    private static final String SELECT_SCOOTER_BY_ID = "SELECT v.id, v.model, v.purchase_price, v.unique_id, " +
            "es.max_speed " +
            "FROM vehicle v " +
            "JOIN electric_scooter es ON v.id = es.id " +
            "WHERE v.id = ? AND v.has_malfunction = 0";
    
    public static List<ScooterDTO> getAllScooters() {
        List<ScooterDTO> scooters = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = connectionPool.checkOut();
            preparedStatement = connection.prepareStatement(SELECT_ALL_SCOOTERS);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                ScooterDTO s = new ScooterDTO();
                s.setId(rs.getLong("id"));
                s.setModel(rs.getString("model"));
                s.setPurchasePrice(rs.getDouble("purchase_price"));
                s.setUniqueId(rs.getString("unique_id"));
                s.setMaxSpeed(rs.getInt("max_speed"));
                
            
                scooters.add(s);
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
        return scooters;
    }
    
    public static ScooterDTO getScooterById(int scooterId) {
    	System.out.println("usao u getcarbyid met");
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        ScooterDTO s = null;

        try {
            connection = connectionPool.checkOut();
            preparedStatement = connection.prepareStatement(SELECT_SCOOTER_BY_ID);
            preparedStatement.setInt(1, scooterId);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                s = new ScooterDTO();
                s.setId(rs.getLong("id"));
                s.setModel(rs.getString("model"));
                s.setPurchasePrice(rs.getDouble("purchase_price"));
                s.setUniqueId(rs.getString("unique_id"));
                s.setMaxSpeed(rs.getInt("max_speed"));
                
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
        return s;
    }

}
