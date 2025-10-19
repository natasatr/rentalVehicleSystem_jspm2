package com.etfbl.ip.rentalcompany.controller;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.etfbl.ip.rentalcompany.beans.ClientBean;
import com.etfbl.ip.rentalcompany.dao.CarDAO;
import com.etfbl.ip.rentalcompany.dao.BicycleDAO;
import com.etfbl.ip.rentalcompany.dao.ScooterDAO;
import com.etfbl.ip.rentalcompany.dao.VehicleDAO;
import com.etfbl.ip.rentalcompany.dao.LocationDAO;
import com.etfbl.ip.rentalcompany.dao.RentalDAO;
import com.etfbl.ip.rentalcompany.dao.ClientDAO;
import com.etfbl.ip.rentalcompany.dto.CarDTO;
import com.etfbl.ip.rentalcompany.dto.BicycleDTO;
import com.etfbl.ip.rentalcompany.dto.ScooterDTO;
import com.etfbl.ip.rentalcompany.dto.ClientDTO;
import com.etfbl.ip.rentalcompany.dto.LocationDTO;
import com.etfbl.ip.rentalcompany.dto.RentalDTO;
import com.etfbl.ip.rentalcompany.dto.VehicleDTO;

@WebServlet("/MainController")
public class MainController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd':'HH:mm");

    public MainController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String address = "/WEB-INF/pages/login.jsp";
        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        if (action == null || action.isEmpty()) {
            if (session.getAttribute("clientBean") != null) {
                address = "/WEB-INF/pages/clientdashboard.jsp";
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        } else if (action.equals("login")) {
            String username = request.getParameter("username");
            String password = request.getParameter("password");

            ClientBean clientBean = new ClientBean();
            if (clientBean.login(username, password)) {
                session.setAttribute("clientBean", clientBean);
                address = "/WEB-INF/pages/clientdashboard.jsp";
            } else {
                request.setAttribute("notification", "Neispravni kredencijali ili korisnik blokiran!");
                address = "/WEB-INF/pages/login.jsp";
            }

        } else if (action.equals("registration")) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String email = request.getParameter("email");
            String phone = request.getParameter("phoneNumber");
            String personalId = request.getParameter("personalId");
            String driverLicense = request.getParameter("driver_license");
            String image = request.getParameter("image");

            if (firstName == null || firstName.trim().isEmpty() ||
                lastName == null || lastName.trim().isEmpty() ||
                username == null || username.trim().isEmpty() || 
                password == null || password.trim().isEmpty() || 
                email == null || email.trim().isEmpty()) {
                address = "/WEB-INF/pages/registration.jsp";
            } else {
                ClientDTO dto = new ClientDTO(0L, firstName, lastName, username, "CLIENT",
                        email, phone, personalId, driverLicense, image, false);

                ClientBean clientBean = new ClientBean();
                if (clientBean.register(dto, password)) {
                    session.setAttribute("notification", "RegistrationOK.");
                    address = "/WEB-INF/pages/login.jsp";
                } else {
                    request.setAttribute("notification", "Registration not ok");
                    address = "/WEB-INF/pages/registration.jsp";
                }
            }
        } else if (action.equals("logout")) {
            session.invalidate();
            address = "/WEB-INF/pages/login.jsp";
        } else if (action.equals("carRental")) {
            if (session.getAttribute("clientBean") != null) {
                address = "/WEB-INF/pages/carRental.jsp"; 
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        } else if (action.equals("bikeRental")) {
            if (session.getAttribute("clientBean") != null) {
                address = "/WEB-INF/pages/bikeRental.jsp"; 
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        } else if (action.equals("scooterRental")) {
            if (session.getAttribute("clientBean") != null) {
                address = "/WEB-INF/pages/scooterRental.jsp"; 
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        } 
        else if (action.equals("returnVehicle")) {
            if (session.getAttribute("clientBean") != null) {
                returnVehicle(request, response);
                return;
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        }else if (action.equals("payment")) {
            if (session.getAttribute("clientBean") != null && session.getAttribute("rentalInfo") != null) {
                address = "/WEB-INF/pages/payment.jsp";
            } else {
                if (session.getAttribute("clientBean") != null) {
                    address = "/WEB-INF/pages/clientdashboard.jsp";
                    request.setAttribute("error", "Please start a rental first.");
                } else {
                    address = "/WEB-INF/pages/login.jsp";
                }
            }
        } else if (action.equals("processRental")) {
            if (session.getAttribute("clientBean") != null) {
                processRental(request, response);
                return;
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        }
        else if (action.equals("completeRide")) {
            if (session.getAttribute("clientBean") != null && session.getAttribute("rentalInfo") != null) {
                completeRide(request, response);
                return;
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        }
        else if (action.equals("dashboard")) {
            if (session.getAttribute("clientBean") != null) {
                address = "/WEB-INF/pages/clientdashboard.jsp";
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        }else if (action.equals("profile")) {
            if (session.getAttribute("clientBean") != null) {
                ClientBean clientBean = (ClientBean) session.getAttribute("clientBean");
                ClientDTO client = clientBean.getClient();
                
                List<RentalDTO> rentals = RentalDAO.getRentalsByUser(client.getId());
                request.setAttribute("rentals", rentals);

                address = "/WEB-INF/pages/profile.jsp";
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        } else if (action.equals("changePassword")) {
            if (session.getAttribute("clientBean") != null) {
                changePassword(request, response);
                return;
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        } else if (action.equals("deactivateAccount")) {
            if (session.getAttribute("clientBean") != null) {
                deactivateAccount(request, response);
                return;
            } else {
                address = "/WEB-INF/pages/login.jsp";
            }
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher(address);
        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    private void changePassword(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String oldPassword = request.getParameter("oldPassword");
            String newPassword = request.getParameter("newPassword");

            ClientBean clientBean = (ClientBean) request.getSession().getAttribute("clientBean");
            Long clientId = clientBean.getClient().getId();
            String username = clientBean.getClient().getUsername();

            boolean success = ClientDAO.changePassword(clientId, oldPassword, newPassword);

            if (success) {
                request.setAttribute("notification", "Password changed successfully!");
            } else {
                request.setAttribute("error", "Invalid old password!");
            }
            request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error while changing password: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
        }
    }

    private void deactivateAccount(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            ClientBean clientBean = (ClientBean) request.getSession().getAttribute("clientBean");
            Long clientId = clientBean.getClient().getId();

            boolean success = ClientDAO.deactivateAccount(clientId);

            if (success) {
                request.getSession().invalidate();
                request.setAttribute("notification", "Your account has been deactivated.");
                request.getRequestDispatcher("/WEB-INF/pages/login.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Account could not be deactivated.");
                request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error while deactivating account: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
        }
    }

    private void processRental(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("clientBean") == null) {
            response.sendRedirect(request.getContextPath() + "/MainController?action=login");
            return;
        }

        try {
            int  id = Integer.parseInt(request.getParameter("vehicle_id"));
            int startLocationId = Integer.parseInt(request.getParameter("startLocationId"));
            int endLocationId = Integer.parseInt(request.getParameter("endLocationId"));
            int rideDuration = Integer.parseInt(request.getParameter("ride_duration"));
            ClientBean clientBean = (ClientBean) session.getAttribute("clientBean");
            Long clientId = clientBean.getClient().getId();
            String driverLicense = request.getParameter("driverLicense");
            String rentalType = request.getParameter("rentalType");
            
           
            VehicleDTO vehicle = null;
            switch (rentalType) {
            case "car":
                vehicle = CarDAO.getCarById(id);
                break;
            case "bike":
                vehicle = BicycleDAO.getBikeById(id);
                break;
            case "scooter":
               vehicle = ScooterDAO.getScooterById(id);
                break;
            default:
                throw new IllegalArgumentException("Unknown rental type: " + rentalType);
        }

            if (vehicle == null) {
            	System.out.println("error");
                request.setAttribute("error", "Vehicle not found.");
                request.getRequestDispatcher("/WEB-INF/pages/clientdashboard.jsp").forward(request, response);
                return;
            } 
            VehicleDAO.updateIsRented(vehicle.getId(), true);
            if (clientBean.getClient().getDriverLicense() == null || clientBean.getClient().getDriverLicense().isEmpty()) {
                boolean updated = ClientDAO.updateDriverLicense(clientId, driverLicense);
                if (updated) {
                    clientBean.getClient().setDriverLicense(driverLicense);
                }
            } 

            LocationDTO startLocation = LocationDAO.getLocationById(startLocationId);
            LocationDTO endLocation = LocationDAO.getLocationById(endLocationId);

            RentalDTO rentalDTO = new RentalDTO();
            rentalDTO.setClientId(clientId);
            rentalDTO.setVehicleId(vehicle.getId());
            rentalDTO.setRideDuration(rideDuration);
            rentalDTO.setStartLocation(startLocation);
            rentalDTO.setEndLocation(endLocation);

            boolean success = RentalDAO.createRental(rentalDTO);

            if (success) {
                System.out.println("bla");
                session.setAttribute("rentalInfo", rentalDTO);
                session.setAttribute("vehicle", vehicle);
                response.sendRedirect(request.getContextPath() + "/MainController?action=payment");
            } else {
                request.setAttribute("error", "Error creating rental. Please try again.");
                
                if ("car".equalsIgnoreCase(rentalType)) {
                    request.getRequestDispatcher("/WEB-INF/pages/carRental.jsp").forward(request, response);
                } else if ("bike".equalsIgnoreCase(rentalType)) {
                    request.getRequestDispatcher("/WEB-INF/pages/bikeRental.jsp").forward(request, response);
                } else if ("scooter".equalsIgnoreCase(rentalType)) {
                    request.getRequestDispatcher("/WEB-INF/pages/scooterRental.jsp").forward(request, response);
                } else {
                    request.getRequestDispatcher("/WEB-INF/pages/clientdashboard.jsp").forward(request, response);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error during rental process: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/pages/clientdashboard.jsp").forward(request, response);
        }
    }
    
    private void completeRide(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	System.out.println("iznajmljivanje zavrseno");
        try {
            Long vehicleId = Long.parseLong(request.getParameter("vehicleId"));
   
            boolean vehicleUpdated = VehicleDAO.updateIsRented(vehicleId, false);
          
            if (vehicleUpdated ) {
            	System.out.println("Update");
            	
            	request.getSession().removeAttribute("vehicle");
            	request.setAttribute("notification", "Ride completed successfully!");
            } else {
                request.setAttribute("error", "Error completing ride. Please try again.");
            }
            request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error completing ride: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/pages/clientdashboard.jsp").forward(request, response);
        }
    }
    
    private void returnVehicle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Long vehicleId = Long.parseLong(request.getParameter("vehicleId"));
            boolean success = VehicleDAO.updateIsRented(vehicleId, false);
            
            if (success) {
                request.setAttribute("notification", "Vehicle returned successfully!");
            } else {
                request.setAttribute("error", "Error returning vehicle. Please try again.");
            }
           
            ClientBean clientBean = (ClientBean) request.getSession().getAttribute("clientBean");
            ClientDTO client = clientBean.getClient();
            List<RentalDTO> rentals = RentalDAO.getRentalsByUser(client.getId());
            request.setAttribute("rentals", rentals);
            
            request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error returning vehicle: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/pages/profile.jsp").forward(request, response);
        }
    }
}