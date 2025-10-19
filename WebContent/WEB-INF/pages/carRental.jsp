<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.etfbl.ip.rentalcompany.dto.CarDTO" %>
<%@ page import="com.etfbl.ip.rentalcompany.dto.LocationDTO" %>
<%@ page import="com.etfbl.ip.rentalcompany.dao.CarDAO" %>
<%@ page import="com.etfbl.ip.rentalcompany.dao.LocationDAO" %>

<%
    List<CarDTO> cars = CarDAO.getAllCars();
    List<LocationDTO> locations = LocationDAO.getAllLocations();
    System.out.println(cars.size() + "  " +locations.size());
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Rent a Car</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        .rental-header {
            background: linear-gradient(135deg, #1d3557, #457b9d);
            color: white;
            padding: 30px 0;
            margin-bottom: 30px;
            border-radius: 0 0 15px 15px;
        }
        
        .blue-form {
            background: linear-gradient(135deg, #1d3557, #457b9d);
            color: white;
            border-radius: 12px;
            padding: 30px;
            box-shadow: 0 10px 30px rgba(29, 53, 87, 0.3);
        }
        
        .blue-form .form-label {
            color: white;
            font-weight: 500;
            margin-bottom: 8px;
        }
        
        .blue-form .form-control, 
        .blue-form .form-select {
            background-color: rgba(255, 255, 255, 0.9);
            border-radius: 8px;
            padding: 12px 15px;
            border: 1px solid rgba(255, 255, 255, 0.3);
            transition: all 0.3s ease;
            color: #1d3557;
        }
        
        .blue-form .form-control:focus, 
        .blue-form .form-select:focus {
            background-color: white;
            border-color: #a8dadc;
            box-shadow: 0 0 0 0.3rem rgba(168, 218, 220, 0.5);
            color: #1d3557;
        }
        
        .blue-form .form-control:read-only {
            background-color: rgba(255, 255, 255, 0.7);
        }
        
        .blue-form .form-text {
            color: rgba(255, 255, 255, 0.8);
            font-size: 13px;
            margin-top: 5px;
        }
        
        .blue-form .form-section-title {
            color: white;
            font-weight: 600;
            margin-bottom: 15px;
            padding-bottom: 8px;
            border-bottom: 2px solid rgba(255, 255, 255, 0.3);
        }
        
        .blue-form .form-section {
            margin-bottom: 20px;
            padding-bottom: 20px;
            border-bottom: 1px solid rgba(255, 255, 255, 0.2);
        }
        
        .blue-form .form-section:last-child {
            border-bottom: none;
            margin-bottom: 0;
            padding-bottom: 0;
        }
        
        .btn-primary {
            background: linear-gradient(135deg, #e63946, #c1121f);
            border: none;
            border-radius: 8px;
            padding: 12px 30px;
            font-weight: 500;
            transition: all 0.3s ease;
            width: 100%;
            margin-top: 15px;
            box-shadow: 0 4px 10px rgba(198, 18, 31, 0.3);
        }
        
        .btn-primary:hover {
            background: linear-gradient(135deg, #c1121f, #a4161a);
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(198, 18, 31, 0.4);
        }
        
        .option-group {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
            gap: 15px;
        }
        
        @media (max-width: 768px) {
            .option-group {
                grid-template-columns: 1fr;
            }
            
            .rental-header {
                padding: 20px 0;
            }
            
            .blue-form {
                padding: 20px;
            }
        }
    </style>
</head>
<body>
<jsp:include page="header.jsp" />

<div class="rental-header">
    <div class="container text-center">
        <h1 class="display-5 fw-bold">Rent a Car</h1>
        <p class="lead">Choose your perfect vehicle and rental details</p>
    </div>
</div>

<div class="container mt-4">
    <div class="blue-form">
        <form action="MainController" method="post">
            <input type="hidden" name="action" value="processRental"/>
            <input type="hidden" name="rentalType" value="car"/>

            <div class="form-section">
                <h3 class="form-section-title">Vehicle Selection</h3>
                <div class="mb-3">
                    <label class="form-label">Select car:</label>
                    <select name="vehicle_id" class="form-select" required>
                        <option value="">Choose a car model</option>
                        <%
                            for(CarDTO car : cars){
                                System.out.println(car.getId());
                        %>
                            <option value="<%=car.getId() %>"> <%=car.getModel()%></option>
                        <%
                            }
                        %>
                    </select>
                </div>
            </div>

            <div class="form-section">
                <h3 class="form-section-title">Rental Locations</h3>
                <div class="option-group">
                    <div class="mb-3">
                        <label class="form-label">Pick-up location:</label>
                        <select name="startLocationId" class="form-select" required>
                            <option value="">Select pick-up location</option>
                            <%
                                for(LocationDTO loc : locations){
                            %>
                                <option value="<%=loc.getId()%>"><%=loc.getName()%></option>
                            <%
                                }
                            %>
                        </select>
                    </div>
                    
                    <div class="mb-3">
                        <label class="form-label">Drop-off location:</label>
                        <select name="endLocationId" class="form-select" required>
                            <option value="">Select drop-off location</option>
                            <%
                                for(LocationDTO loc : locations){
                            %>
                                <option value="<%=loc.getId()%>"><%=loc.getName()%></option>
                            <%
                                }
                            %>
                        </select>
                    </div>
                </div>
            </div>

            <div class="form-section">
                <h3 class="form-section-title">Rental Period</h3>
                <div class="mb-3">
                    <label class="form-label">Duration (days):</label>
                    <input type="number" name="ride_duration" class="form-control" min="1" required />
                    <div class="form-text">Please enter the number of days you wish to rent the vehicle.</div>
                </div>
            </div>

            <div class="form-section">
                <h3 class="form-section-title">Driver Information</h3>
                <div class="option-group">
                    <div class="mb-3">
                        <label class="form-label">Personal ID number:</label>
                        <input type="text" name="personal_id" class="form-control" 
                               value="<%= ((com.etfbl.ip.rentalcompany.beans.ClientBean)session.getAttribute("clientBean")).getClient().getPersonalId() %>" 
                               required/>
                        <div class="form-text">Your account ID number</div>
                    </div>
                    
                    <div class="mb-3">
                        <label class="form-label">Driver license number:</label>
                        <input type="text" name="driverLicense" class="form-control" 
                               value="<%= ((com.etfbl.ip.rentalcompany.beans.ClientBean)session.getAttribute("clientBean")).getClient().getDriverLicense() %>"
                               required/>
                        <div class="form-text">Enter your valid driver's license number</div>
                    </div>
                </div>
            </div>

            <button type="submit" class="btn btn-primary">Confirm Rental</button>
        </form>
    </div>
</div>

<jsp:include page="footer.jsp" />

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>