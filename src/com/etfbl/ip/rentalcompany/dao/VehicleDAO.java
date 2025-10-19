package com.etfbl.ip.rentalcompany.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.etfbl.ip.rentalcompany.util.ConnectionPool;

public class VehicleDAO {
	private static final ConnectionPool connectionPool = ConnectionPool.getConnectionPool();
	private static final String UPDATE_IS_RENTED = "update vehicle set is_rented=? where id=?";
	
	public static boolean updateIsRented(Long vehicleId, Boolean rented) {
        boolean success = false;
        Connection connection = null;
        PreparedStatement ps = null;
        try {
            connection = connectionPool.checkOut();
            ps = connection.prepareStatement(UPDATE_IS_RENTED);
            ps.setBoolean(1, rented);
            ps.setLong(2, vehicleId);
            success = ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (ps != null)
            	try {
            		ps.close(); 
            	} catch (SQLException e) {
            		e.printStackTrace();
            	}
            if (connection != null)
            	connectionPool.checkIn(connection);
        }
        return success;
    }

}
