<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Client Dashboard - Rental Company</title>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        margin: 0;
        padding: 0;
        min-height: 100vh;
        background: #f5f5f5;
        display: flex;
        flex-direction: column;
    }

    .dashboard-container {
        padding: 2rem;
        flex: 1;
    }

    .dashboard-title {
        text-align: center;
        margin-bottom: 2rem;
        color: #2c3e50;
        font-size: 2.5rem;
        font-weight: 700;
    }

    .cards-container {
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
        gap: 2rem;
        max-width: 1200px;
        margin: 0 auto;
        padding: 0 1rem;
    }

    .admin-card {
        background: linear-gradient(135deg, #1d3557, #457b9d);
        color: white;
        border-radius: 12px;
        cursor: pointer;
        transition: transform 0.2s ease-in-out;
        box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
        border: none;
    }

    .admin-card:hover {
        transform: scale(1.05);
        box-shadow: 0 12px 25px rgba(0, 0, 0, 0.2);
    }

    .card-body {
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        height: 200px;
        padding: 2rem;
    }

    .card-icon {
        font-size: 3rem;
        margin-bottom: 1rem;
    }

    .card-title {
        font-size: 1.5rem;
        font-weight: 600;
        margin: 0;
        text-align: center;
    }

    @media (max-width: 768px) {
        .cards-container {
            grid-template-columns: 1fr;
            max-width: 400px;
        }
        
        .dashboard-title {
            font-size: 2rem;
        }
    }
</style>
</head>
<body>
    <jsp:include page="header.jsp" />
    
    <div class="dashboard-container">
        <h1 class="dashboard-title">Main Client Dashboard</h1>
        
        <div class="cards-container">
            <div class="card admin-card text-center" onclick="navigateTo('scooter')">
                <div class="card-body">
                    <i class="fas fa-bicycle card-icon"></i>
                    <h5 class="card-title">Rent a electric scooter</h5>
                </div>
            </div>
            
            <div class="card admin-card text-center" onclick="navigateTo('bike')">
                <div class="card-body">
                    <i class="fas fa-bicycle card-icon"></i>
                    <h5 class="card-title">Rent a electric bike</h5>
                </div>
            </div>
            
            <div class="card admin-card text-center" onclick="navigateTo('car')">
                <div class="card-body">
                    <i class="fas fa-car card-icon"></i>
                    <h5 class="card-title">Rent a electric car </h5>
                </div>
            </div>
            
            <div class="card admin-card text-center" onclick="navigateTo('profile')">
                <div class="card-body">
                    <i class="fas fa-user-circle card-icon"></i>
                    <h5 class="card-title">Profile</h5>
                </div>
            </div>
        </div>
    </div>
    
    <jsp:include page="footer.jsp" />
    
    <script>
    function navigateTo(type) {
        switch(type) {
            case 'scooter':
                window.location.href = 'MainController?action=scooterRental';
                break;
            case 'bike':
                window.location.href = 'MainController?action=bikeRental';
                break;
            case 'car':
                window.location.href = 'MainController?action=carRental';
                break;
            case 'profile':
                window.location.href = 'MainController?action=profile';
                break;
        }
    }
    </script>
</body>
</html>