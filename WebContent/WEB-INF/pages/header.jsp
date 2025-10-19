<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Electrical Vehicle Rental</title>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<style>
	.navbar {
        background: linear-gradient(90deg, #2c3e50 0%, #4b6cb7 100%);
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
        padding: 0.6rem 1rem;
        font-size: 1.1rem;
        display: flex;
        justify-content: space-between;
        align-items: center;
    }

    .navbar-container {
        display: flex;
        justify-content: space-between;
        align-items: center;
        width: 100%;
    }

    .navbar-brand {
        font-weight: 700;
        font-size: 1.6rem;
        background: linear-gradient(45deg, #fff, #a1c4fd);
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;
        display: flex;
        align-items: center;
        gap: 10px;
        text-decoration: none;
    }

    .navbar-nav {
        display: flex;
        list-style: none;
        margin: 0;
        padding: 0;
        gap: 10px;
    }

    .navbar-nav .nav-link {
        color: rgba(255, 255, 255, 0.85);
        font-weight: 500;
        padding: 0.5rem 1rem;
        border-radius: 6px;
        transition: all 0.3s ease;
        cursor: pointer;
        text-decoration: none;
        display: flex;
        align-items: center;
        gap: 5px;
    }

    .navbar-nav .nav-link:hover {
        color: #fff;
        background: rgba(255, 255, 255, 0.15);
        transform: translateY(-2px);
    }

    .navbar-nav .nav-link.btn-logout {
        background: rgba(255, 255, 255, 0.1);
        border: 1px solid rgba(255, 255, 255, 0.3);
    }

    .navbar-nav .nav-link.btn-logout:hover {
        background: rgba(255, 255, 255, 0.2);
    }
    
    @media (max-width: 768px) {
        .navbar-container {
            flex-direction: column;
            gap: 10px;
        }
        
        .navbar-nav {
            width: 100%;
            justify-content: flex-end;
        }
    }
</style>
</head>
<body>
<nav class="navbar">
    <div class="navbar-container">
        <a class="navbar-brand" href="MainController">
            <i class="fas fa-car"></i>Electrical Vehicle Rental
        </a>
        
        <ul class="navbar-nav">
            <%
                boolean isLoggedIn = session.getAttribute("clientBean") != null;
                
                if(isLoggedIn) {
            %>
            <li>
                <a class="nav-link btn-logout" href="MainController?action=logout">
                    <i class="fas fa-sign-out-alt"></i> Logout
                </a>
            </li>
            <%
                } else {
            %>
            <li>
                <a class="nav-link" href="MainController">
                    <i class="fas fa-sign-in-alt"></i> Login
                </a>
            </li>
            <li>
                <a class="nav-link" href="MainController?action=registration">
                    <i class="fas fa-user-plus"></i> Register
                </a>
            </li>
            <%
                }
            %>
        </ul>
    </div>
</nav>