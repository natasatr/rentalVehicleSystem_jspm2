<%@page import="java.util.List"%>
<%@page import="com.etfbl.ip.rentalcompany.dto.RentalDTO"%>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="com.etfbl.ip.rentalcompany.beans.ClientBean" %>
<%@ page import="com.etfbl.ip.rentalcompany.dto.ClientDTO" %>
<%
    ClientBean clientBean = (ClientBean) session.getAttribute("clientBean");
    ClientDTO client = null;
    if (clientBean != null) {
        client = clientBean.getClient();
    }
    List<RentalDTO> rentals = (List<RentalDTO>) request.getAttribute("rentals");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Profile</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        :host {
            display: block;
        }
        
        .profile-header {
            background: linear-gradient(135deg, #1d3557, #457b9d);
            color: white;
            padding: 2rem 0;
            margin-bottom: 2rem;
            border-radius: 0 0 15px 15px;
        }
        
        .profile-content {
            padding: 0 1.5rem;
        }
        
        .card {
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 4px 15px rgba(29, 53, 87, 0.15);
            margin-bottom: 2rem;
            border: none;
        }
        
        .card-header {
            background: linear-gradient(135deg, #1d3557, #457b9d);
            color: white;
            font-weight: 600;
            padding: 1rem 1.5rem;
            border: none;
        }
        
        .card-body {
            padding: 1.5rem;
        }
        
        .info-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
            gap: 1.5rem;
        }
        
        .info-item {
            margin-bottom: 0.5rem;
            padding-bottom: 0.5rem;
            border-bottom: 1px solid rgba(29, 53, 87, 0.1);
        }
        
        .info-item strong {
            color: #1d3557;
            display: block;
            margin-bottom: 0.25rem;
            font-size: 0.9rem;
        }
        
        .info-item span {
            color: #457b9d;
            font-size: 1.1rem;
        }
        
        .btn-primary {
            background: linear-gradient(135deg, #1d3557, #457b9d);
            border: none;
            border-radius: 6px;
            padding: 10px 20px;
            font-weight: 500;
            transition: all 0.3s ease;
        }
        
        .btn-primary:hover {
            background: linear-gradient(135deg, #457b9d, #1d3557);
            transform: translateY(-2px);
            box-shadow: 0 4px 8px rgba(29, 53, 87, 0.3);
        }
        
        .table.custom-table.custom-theme {
            background: linear-gradient(135deg, #f8f9fa, #e9ecef) !important;
            color: #1d3557 !important;
            border-radius: 12px !important;
            overflow: hidden !important;
            border-collapse: separate !important;
            box-shadow: 0 4px 15px rgba(29, 53, 87, 0.2) !important;
            width: 100%;
            margin-bottom: 0;
        }

        .table.custom-table.custom-theme .custom-thead {
            background: linear-gradient(135deg, #1d3557, #457b9d) !important;
        }

        .table.custom-table.custom-theme .custom-thead tr {
            background: transparent !important;
        }

        .table.custom-table.custom-theme .custom-thead th {
            color: white !important;
            text-align: center !important;
            font-weight: 600 !important;
            padding: 16px 12px !important;
            border: none !important;
            font-size: 15px !important;
            background: transparent !important;
            letter-spacing: 0.5px;
            border-bottom: 2px solid rgba(255, 255, 255, 0.2) !important;
        }

        .table.custom-table.custom-theme .custom-tbody .custom-row {
            background-color: rgba(255, 255, 255, 0.9) !important;
            color: #1d3557 !important;
            transition: all 0.3s ease !important;
            border-bottom: 1px solid rgba(29, 53, 87, 0.1) !important;
        }

        .table.custom-table.custom-theme .custom-tbody .custom-row:last-child {
            border-bottom: none !important;
        }

        .table.custom-table.custom-theme .custom-tbody .custom-row.alt-row {
            background-color: rgba(69, 123, 157, 0.08) !important;
        }

        .table.custom-table.custom-theme .custom-tbody td {
            background-color: transparent !important;
            color: #1d3557 !important;
            vertical-align: middle !important;
            text-align: center !important;
            padding: 14px 12px !important;
            border-color: rgba(29, 53, 87, 0.1) !important;
            font-weight: 500;
        }

        .table.custom-table.custom-theme .custom-btn.btn-danger {
            background: linear-gradient(135deg, #e63946, #c1121f) !important;
            border: none !important;
            transition: all 0.3s ease !important;
            border-radius: 6px !important;
            padding: 8px 16px !important;
            font-weight: 500 !important;
            box-shadow: 0 2px 5px rgba(198, 18, 31, 0.3) !important;
            color: white !important;
        }

        .table.custom-table.custom-theme .custom-btn.btn-danger:hover {
            background: linear-gradient(135deg, #c1121f, #a4161a) !important;
            transform: translateY(-2px) !important;
            box-shadow: 0 4px 8px rgba(198, 18, 31, 0.4) !important;
        }
        
        .table.custom-table.custom-theme .custom-btn.btn-success {
            background: linear-gradient(135deg, #2a9d8f, #1a936f) !important;
            border: none !important;
            transition: all 0.3s ease !important;
            border-radius: 6px !important;
            padding: 8px 16px !important;
            font-weight: 500 !important;
            box-shadow: 0 2px 5px rgba(26, 147, 111, 0.3) !important;
            color: white !important;
        }

        .table.custom-table.custom-theme .custom-btn.btn-success:hover {
            background: linear-gradient(135deg, #1a936f, #137a60) !important;
            transform: translateY(-2px) !important;
            box-shadow: 0 4px 8px rgba(26, 147, 111, 0.4) !important;
        }

        .table.custom-table.custom-theme .custom-tbody .custom-row:hover {
            background-color: rgba(69, 123, 157, 0.15) !important;
        }

        .table.custom-table.custom-theme .custom-tbody .custom-row.alt-row:hover {
            background-color: rgba(69, 123, 157, 0.2) !important;
        }
        
        .alert {
            border-radius: 10px;
            border: none;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }
        
        .alert-success {
            background: linear-gradient(135deg, #a8dadc, #f1faee);
            color: #1d3557;
        }
        
        .alert-danger {
            background: linear-gradient(135deg, #ffadad, #ffd6a5);
            color: #6a040f;
        }
        
        .alert-info {
            background: linear-gradient(135deg, #caf0f8, #90e0ef);
            color: #03045e;
        }
    </style>
</head>
<body class="bg-light">
<jsp:include page="header.jsp" />

<div class="profile-header">
    <div class="container">
        <h1 class="display-5 fw-bold">User Profile</h1>
        <p class="lead">Manage your account information and rental history</p>
    </div>
</div>

<div class="container profile-content">
    <%
        String notification = (String) request.getAttribute("notification");
        String error = (String) request.getAttribute("error");
        if (notification != null) {
    %>
        <div class="alert alert-success mb-4"><%= notification %></div>
    <% } else if (error != null) { %>
        <div class="alert alert-danger mb-4"><%= error %></div>
    <% } %>

    <div class="card mb-4">
        <div class="card-header">User Information</div>
        <div class="card-body">
            <% if (client != null) { %>
            <div class="info-grid">
                <div class="info-item">
                    <strong>First Name</strong>
                    <span><%= client.getFirstName() %></span>
                </div>
                <div class="info-item">
                    <strong>Last Name</strong>
                    <span><%= client.getLastName() %></span>
                </div>
                <div class="info-item">
                    <strong>Username</strong>
                    <span><%= client.getUsername() %></span>
                </div>
                <div class="info-item">
                    <strong>Email</strong>
                    <span><%= client.getEmail() %></span>
                </div>
                <div class="info-item">
                    <strong>Phone</strong>
                    <span><%= client.getPhoneNumber() %></span>
                </div>
                <div class="info-item">
                    <strong>Driver License</strong>
                    <span><%= client.getDriverLicense() %></span>
                </div>
                <div class="info-item">
                    <strong>Personal ID</strong>
                    <span><%= client.getPersonalId() %></span>
                </div>
            </div>
            <% } %>
        </div>
    </div>

    <div class="row">
        <div class="col-md-6">
            <div class="card mb-4">
                <div class="card-header">Change Password</div>
                <div class="card-body">
                    <form method="post" action="MainController">
                        <input type="hidden" name="action" value="changePassword">
                        <div class="mb-3">
                            <label class="form-label">Old Password</label>
                            <input type="password" class="form-control" name="oldPassword" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">New Password</label>
                            <input type="password" class="form-control" name="newPassword" required>
                        </div>
                        <button type="submit" class="btn btn-primary w-100">Change Password</button>
                    </form>
                </div>
            </div>
        </div>
        
        <div class="col-md-6">
            <div class="card mb-4">
                <div class="card-header">Deactivate Account</div>
                <div class="card-body">
                    <p class="text-muted">Once you deactivate your account, there is no going back. Please be certain.</p>
                    <form method="post" action="MainController" 
                          onsubmit="return confirm('Are you sure you want to deactivate your account? This action cannot be undone.');">
                        <input type="hidden" name="action" value="deactivateAccount">
                        <button type="submit" class="btn btn-danger w-100">Deactivate Account</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <div class="card mb-4">
        <div class="card-header">Your Rentals</div>
        <div class="card-body p-0">
            <% if (rentals != null && !rentals.isEmpty()) { %>
            <div class="table-responsive">
                <table class="table custom-table custom-theme mb-0">
                    <thead class="custom-thead">
                        <tr>
                            <th>Vehicle Type</th>
                            <th>Unique ID</th>
                            <th>Start Location</th>
                            <th>End Location</th>
                            <th>Duration (days)</th>
                            <th>Rental Date</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody class="custom-tbody">
                        <% for (int i = 0; i < rentals.size(); i++) { 
                            RentalDTO r = rentals.get(i);
                        %>
                        <tr class="custom-row <%= i % 2 == 0 ? "alt-row" : "" %>">
                            <td><%= r.getVehicleType() %></td>
                            <td><%= r.getVehicleUniqueId() %></td>
                            <td><%= r.getStartLocation().getName() %></td>
                            <td><%= r.getEndLocation().getName() %></td>
                            <td><%= r.getRideDuration() %></td>
                            <td><%= r.getRentalDate() %></td>
	                        <td>
							    <form method="post" action="MainController" style="margin: 0;" 
							          onsubmit="return handleReturn(this, <%= r.getVehicleId() %>)">
							        <input type="hidden" name="action" value="returnVehicle">
							        <input type="hidden" name="vehicleId" value="<%= r.getVehicleId() %>">
							        <input type="hidden" name="isReturning" value="true">
							        <button type="submit" 
									        class="btn <%= "true".equals(request.getParameter("isReturning")) &&
									                       String.valueOf(r.getVehicleId()).equals(request.getParameter("vehicleId")) 
									                       ? "btn-secondary" : "btn-success" %> custom-btn"
									        <%= "true".equals(request.getParameter("isReturning")) &&
									             String.valueOf(r.getVehicleId()).equals(request.getParameter("vehicleId")) 
									             ? "disabled" : "" %>>
									    <%= "true".equals(request.getParameter("isReturning")) &&
									         String.valueOf(r.getVehicleId()).equals(request.getParameter("vehicleId")) 
									         ? "Returning..." : "Return Vehicle" %>
									</button>
							    </form>
							</td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
            <% } else { %>
                <div class="alert alert-info m-3">You have no rentals yet.</div>
            <% } %>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
function handleReturn(form, vehicleId) {
    const button = form.querySelector('button[type="submit"]');
    button.disabled = true;
    button.textContent = 'Returning...';
    button.classList.remove('btn-success');
    button.classList.add('btn-secondary');
    const hiddenInput = document.createElement('input');
    hiddenInput.type = 'hidden';
    hiddenInput.name = 'returningVehicleId';
    hiddenInput.value = vehicleId;
    form.appendChild(hiddenInput);
    
    return true;
}
</script>
</body>
</html>