package com.etfbl.ip.rentalcompany.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.etfbl.ip.rentalcompany.dto.LocationDTO;
import com.etfbl.ip.rentalcompany.util.ConnectionPool;

public class LocationDAO {
	
	private static final String SELECT_ALL_LOCATIONS = "select id, location_name, positionx, positiony from location";
	private static final String SELECT_LOCATION_BY_ID = "SELECT id, location_name, positionx, positiony FROM location WHERE id = ?";
	private static final ConnectionPool connectionPool = ConnectionPool.getConnectionPool();
	
	public static List<LocationDTO> getAllLocations() {
		List<LocationDTO> locations = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;

        try {
            connection = connectionPool.checkOut();
            preparedStatement = connection.prepareStatement(SELECT_ALL_LOCATIONS);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                LocationDTO loc = new LocationDTO();
                loc.setId(rs.getInt("id"));
                loc.setName(rs.getString("location_name"));
                loc.setPositionX(rs.getDouble("positionx"));
                loc.setPositionY(rs.getDouble("positiony"));

                locations.add(loc);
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
        return locations;
	}
	public static LocationDTO getLocationById(int id) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        LocationDTO location = null;

        try {
            connection = connectionPool.checkOut();
            preparedStatement = connection.prepareStatement(SELECT_LOCATION_BY_ID);
            preparedStatement.setInt(1, id);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                location = new LocationDTO();
                location.setId(rs.getInt("id"));
                location.setName(rs.getString("location_name"));
                location.setPositionX(rs.getDouble("positionx"));
                location.setPositionY(rs.getDouble("positiony"));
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
        return location;
    }

}
