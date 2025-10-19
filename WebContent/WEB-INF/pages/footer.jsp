<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.Calendar" %>
<%
    int currentYear = Calendar.getInstance().get(Calendar.YEAR);
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<style>
    footer {
        background: linear-gradient(90deg, #2c3e50 0%, #4b6cb7 100%);
        color: white;
        padding: 1.5rem 0;
        text-align: center;
        margin-top: auto;
        width: 100%;
        bottom: 0;
    }

    footer p {
        margin: 0;
        font-size: 1.1rem;
        display: flex;
        align-items: center;
        justify-content: center;
        gap: 8px;
    }
</style>
</head>
<body>
	<footer class="footer">
	    <div class="container text-center">
	        <p class="mb-0">
	            <i class="far fa-copyright"></i> <%= currentYear %> Electric Vehicle Rental. All rights reserved.
	        </p>
	    </div>
	</footer>
</body>
</html>