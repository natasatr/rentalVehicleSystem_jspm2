package com.etfbl.ip.rentalcompany.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.etfbl.ip.rentalcompany.dto.ClientDTO;
import com.etfbl.ip.rentalcompany.util.ConnectionPool;
import com.etfbl.ip.rentalcompany.util.DBUtil;

public class ClientDAO {
	
	private static final ConnectionPool connectionPool = ConnectionPool.getConnectionPool();
	private static final String LOGIN_SQL ="select u.id, u.first_name, u.last_name, u.username, u.role, u.email, " +
            "c.phone_number, c.personal_id, c.driver_license, c.image, c.blocked " +
			"from user u join client c on u.id=c.id " +
            "where u.username=? and u.password=? and u.role='CLIENT' and c.blocked=0";

    private static final String INSERT_USER_SQL = "insert into user (first_name, last_name, username, password, email, role) values (?,?,?,?,?,?)";

    private static final String INSERT_CLIENT_SQL ="insert into client (id, phone_number, personal_id, image, blocked) values (?,?,?,?,?)";
    
    private static final String UPDATE_PASSWORD_SQL = "update user set password=? where id=? and password=?";
    private static final String DEACTIVATE_ACCOUNT_SQL = "update client set blocked=1 where id=?";
    
    private static final String UPDATE_DRIVER_LICENSE = "UPDATE client SET driver_license=? WHERE id=?";
    

    public static ClientDTO login(String username, String password) {
        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        ClientDTO client = null;
        try {
            connection = connectionPool.checkOut();
            ps = DBUtil.prepareStatement(connection, LOGIN_SQL, false, username, password);
            rs = ps.executeQuery();
            if (rs.next()) {
                client = new ClientDTO(
                		rs.getLong("id"),
                	    rs.getString("first_name"),
                	    rs.getString("last_name"),
                	    rs.getString("username"),
                	    rs.getString("role"),
                	    rs.getString("email"),
                	    rs.getString("phone_number"),
                	    rs.getString("driver_license"),
                	    rs.getString("personal_id"),
                	    rs.getString("image"),
                	    rs.getBoolean("blocked")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(connection, ps, rs);
        }
        return client;
    }

    public static boolean register(ClientDTO client, String password) {
        Connection conn = null;
        PreparedStatement psUser = null;
        PreparedStatement psClient = null;
        ResultSet rsKeys = null;
        boolean result = false;

        try {
            conn = connectionPool.checkOut();
            
            psUser = DBUtil.prepareStatement(conn, INSERT_USER_SQL, true,
                    client.getFirstName(),
                    client.getLastName(),
                    client.getUsername(),
                    password,
                    client.getEmail(),
                    "CLIENT"
            );
            
            int userInserted = psUser.executeUpdate();
            if (userInserted == 0) {
                return false; 
            }
            
            rsKeys = psUser.getGeneratedKeys();
            Long userId = null;
            if (rsKeys.next()) {
                userId = rsKeys.getLong(1);
            }

            if (userId == null) {
                return false; 
            }
            
            psClient = DBUtil.prepareStatement(conn, INSERT_CLIENT_SQL, false,
                    userId,
                    client.getPhoneNumber(),
                    client.getPersonalId(),
                    client.getImage(),
                    false
            );
            
            result = psClient.executeUpdate() == 1;
            
        } catch (Exception e) {
            e.printStackTrace();
            result = false;
        } finally {
            DBUtil.close(rsKeys);
            DBUtil.close(psClient);
            DBUtil.close(psUser);
            DBUtil.close(conn);
        }
        return result;
    }
	
    public static boolean changePassword(Long userId, String oldPass, String newPass) {
    	Connection conn = null;
    	PreparedStatement ps = null;
    	boolean result = false;
    	
    	try {
    		conn = connectionPool.checkOut();
    		ps = DBUtil.prepareStatement(conn, UPDATE_PASSWORD_SQL, false, newPass, userId, oldPass);
    		result = ps.executeUpdate() == 1;
    	} catch(Exception e) {
    		e.printStackTrace();
    	} finally {
			DBUtil.close(ps);
			DBUtil.close(conn);
			
		}
    	return result;
    	
    }
    
    public static boolean deactivateAccount(Long userId) {
    	Connection conn = null;
    	PreparedStatement ps = null;
    	boolean result = false;
    	
    	try {
    		conn = connectionPool.checkOut();
    		ps = DBUtil.prepareStatement(conn, DEACTIVATE_ACCOUNT_SQL, false, userId);
    		result = ps.executeUpdate() == 1;
    	} catch(Exception e) {
    		e.printStackTrace();
    	} finally {
			DBUtil.close(ps);
			DBUtil.close(conn);
		}
    	return result;
    }

    public static boolean updateDriverLicense(Long clientId, String driverLicense) {
        boolean success = false;
        Connection connection = null;
        PreparedStatement ps = null;
        try {
            connection = connectionPool.checkOut();
            ps = connection.prepareStatement(UPDATE_DRIVER_LICENSE);
            ps.setString(1, driverLicense);
            ps.setLong(2, clientId);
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
