package com.etfbl.ip.rentalcompany.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.etfbl.ip.rentalcompany.dto.BicycleDTO;
import com.etfbl.ip.rentalcompany.dto.CarDTO;
import com.etfbl.ip.rentalcompany.dto.LocationDTO;
import com.etfbl.ip.rentalcompany.dto.RentalDTO;
import com.etfbl.ip.rentalcompany.dto.VehicleDTO;
import com.etfbl.ip.rentalcompany.util.ConnectionPool;

public class RentalDAO {
	private static final ConnectionPool connectionPool = ConnectionPool.getConnectionPool();

    private static final String INSERT_SQL = "insert into rental (client_id, vehicle_id, start_location_id, end_location_id, ride_duration, date_time_renting) values (?,?,?,?,?,NOW())";

    private static final String SELECT_BY_USER = "select r.id as rental_id, "
    		+ "r.date_time_renting, r.ride_duration, r.vehicle_id, v.model, "
    		+ "v.unique_id, v.purchase_price, sl.id as start_id, sl.location_name as start_name, "
    		+ "sl.positionx as start_x, sl.positiony as start_y, el.id as end_id, el.location_name as end_name, "
    		+ "el.positionx as end_x, el.positiony as end_y "
    		+ "from rental r join vehicle v on r.vehicle_id = v.id "
    		+ "join location sl on r.start_location_id = sl.id "
    		+ "join location el on r.end_location_id = el.id where r.client_id = ?";

    public static boolean createRental(RentalDTO rental) {
    	System.out.println("pozvala se ova meroda");
        boolean result = false;
        Connection connection = null;
        PreparedStatement ps = null;

        try {
            connection = connectionPool.checkOut();
            ps = connection.prepareStatement(INSERT_SQL);
            ps.setLong(1, rental.getClientId());
            ps.setLong(2, rental.getVehicleId());
            ps.setInt(3, rental.getStartLocation().getId());
            ps.setInt(4, rental.getEndLocation().getId());
            ps.setInt(5, rental.getRideDuration());

            result = ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (ps != null) {
                try { ps.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (connection != null) {
                connectionPool.checkIn(connection);
            }
        }
        return result;
    }
    
    public static List<RentalDTO> getRentalsByUser(Long clientId) {
        List<RentalDTO> rentals = new ArrayList<>();
        String sql = "select r.id, r.date_time_renting, r.ride_duration, " +
                     "v.id as vehicle_id, v.model, v.unique_id, v.purchase_price, " +
                     "sl.id as start_id, sl.location_name as start_name, sl.positionx as start_x, sl.positiony as start_y, " +
                     "el.id as end_id, el.location_name as end_name, el.positionx as end_x, el.positiony as end_y " +
                     "from rental r " +
                     "join vehicle v on r.vehicle_id=v.id " +
                     "join location sl on r.start_location_id=sl.id " +
                     "join location el on r.end_location_id=el.id " +
                     "where r.client_id=?";

        try (Connection connection = connectionPool.checkOut();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, clientId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    RentalDTO rental = new RentalDTO();
                    rental.setId(rs.getLong("id"));
                    rental.setRentalDate(rs.getTimestamp("date_time_renting"));
                    rental.setRideDuration(rs.getInt("ride_duration"));
                    rental.setClientId(clientId);

                    String uniqueId = rs.getString("unique_id");
                    rental.setVehicleId(rs.getLong("vehicle_id"));
                    rental.setVehicleUniqueId(uniqueId);

            
                    if (uniqueId != null) {
                        String uid = uniqueId.toUpperCase();
                        if (uid.startsWith("CAR")) rental.setVehicleType("Car");
                        else if (uid.startsWith("BIKE")) rental.setVehicleType("Bike");
                        else if (uid.startsWith("SCOOTER")) rental.setVehicleType("Scooter");
                        else rental.setVehicleType("Unknown");
                    } else {
                        rental.setVehicleType("Unknown");
                    }

                    LocationDTO start = new LocationDTO(
                        rs.getInt("start_id"),
                        rs.getString("start_name"),
                        rs.getDouble("start_x"),
                        rs.getDouble("start_y")
                    );
                    rental.setStartLocation(start);

                    LocationDTO end = new LocationDTO(
                        rs.getInt("end_id"),
                        rs.getString("end_name"),
                        rs.getDouble("end_x"),
                        rs.getDouble("end_y")
                    );
                    rental.setEndLocation(end);

                    rentals.add(rental);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rentals;
    }


	
}
