<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login - Rental Company</title>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        margin: 0;
        padding: 0;
        min-height: 100vh;
        background: lightgrey;
        display: flex;
        flex-direction: column;
    }

    .login-container {
        display: flex;
        justify-content: center;
        align-items: center;
        flex: 1;
        padding: 20px;
    }

    .login-card {
        background: linear-gradient(90deg, #4b6cb7 0%, #2c3e50 100%);
        padding: 2.5rem;
        border-radius: 12px;
        max-width: 450px;
        width: 100%;
        box-shadow: 0 15px 35px rgba(0, 0, 0, 0.25);
        border: 1px solid rgba(255, 255, 255, 0.3);
    }

    .title {
        margin-bottom: 2rem;
        font-weight: 700;
        text-align: center;
        color: #f7f7f7;
        font-size: 1.8rem;
        position: relative;
        padding-bottom: 0.75rem;
    }

    .title::after {
        content: '';
        position: absolute;
        bottom: 0;
        left: 50%;
        transform: translateX(-50%);
        width: 60px;
        height: 4px;
        background: #ffffff;
        border-radius: 2px;
    }

    .mb-3 {
        margin-bottom: 1.5rem;
    }

    .form-label {
        font-weight: 600;
        color: #fdfeff;
        margin-bottom: 0.5rem;
        display: block;
    }

    .form-control {
        background-color: #ffffff;
        border: none;
        padding: 0.75rem 1rem;
        color: #2c3e50;
        font-weight: 500;
        transition: all 0.3s ease;
        border-radius: 8px;
        box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        width: 100%;
        box-sizing: border-box;
    }

    .form-control::placeholder {
        color: #6c757d;
        opacity: 1;
    }

    .form-control:focus {
        background-color: #ffffff;
        color: #2c3e50;
        box-shadow: 0 0 0 3px rgba(44, 62, 80, 0.25);
        border: none;
        outline: none;
    }

    .btn-primary {
        padding: 0.75rem 1.5rem;
        border-radius: 8px;
        font-weight: 600;
        transition: all 0.3s ease;
        border: none;
        text-transform: uppercase;
        letter-spacing: 0.5px;
        width: 100%;
        background: rgba(255, 255, 255, 0.15);
        color: white;
        border: 1px solid rgba(255, 255, 255, 0.3);
        cursor: pointer;
    }

    .btn-primary:hover {
        background: rgba(255, 255, 255, 0.25);
        transform: translateY(-2px);
        box-shadow: 0 6px 15px rgba(0, 0, 0, 0.2);
        color: white;
    }

    .text-center {
        text-align: center;
        margin-top: 1.5rem;
        padding-top: 1.5rem;
        border-top: 1px solid rgba(255, 255, 255, 0.2);
    }

    .link-light {
        color: #f3f5f8;
        text-decoration: none;
        font-weight: 600;
        transition: all 0.3s ease;
        display: inline-block;
    }

    .link-light:hover {
        color: #ffffff;
        text-decoration: underline;
        transform: translateX(5px);
    }

    .notification {
        background: rgba(255, 255, 255, 0.9);
        color: #dc3545;
        border: none;
        border-radius: 8px;
        padding: 0.75rem 1rem;
        margin-top: 1.5rem;
        font-weight: 500;
        text-align: center;
    }

    @media (max-width: 576px) {
        .login-card {
            padding: 2rem 1.5rem;
        }
        
        .title {
            font-size: 1.5rem;
        }
    }
</style>
</head>
<body>
    <jsp:include page="header.jsp" />
    
    <div class="login-container">
        <div class="login-card">
            <h4 class="title">Login</h4>
            <form action="MainController" method="post">
                <input type="hidden" name="action" value="login"/>
                
                <div class="mb-3">
                    <label class="form-label">Username</label>
                    <input type="text" class="form-control" name="username" placeholder="Username" required/>
                </div>
                
                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" class="form-control" name="password" placeholder="Password" required/>
                </div>
                
                <button type="submit" class="btn-primary">Login</button>
            </form>
            
            <div class="text-center">
                <a href="MainController?action=registration" class="link-light">Don't have an account? Register</a>
            </div>
            
            <% if(request.getAttribute("notification") != null) { %>
                <div class="notification">
                    <%= request.getAttribute("notification") %>
                </div>
            <% } %>
        </div>
    </div>
    
    <jsp:include page="footer.jsp" />
</body>
</html>