<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.etfbl.ip.rentalcompany.dto.RentalDTO" %>
<%@ page import="com.etfbl.ip.rentalcompany.dto.VehicleDTO" %>
<%@ page import="java.util.Random" %>

<%
    RentalDTO rentalInfo = (RentalDTO) session.getAttribute("rentalInfo");
    VehicleDTO vehicle = (VehicleDTO) session.getAttribute("vehicle");
    Random random = new Random();
    int paymentAmount = random.nextInt(451) + 50;
    int totalHours = rentalInfo.getRideDuration() * 24;
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Payment</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        .payment-header {
            background: linear-gradient(135deg, #1d3557, #457b9d);
            color: white;
            padding: 30px 0;
            margin-bottom: 30px;
            border-radius: 0 0 15px 15px;
        }
        
        .payment-card {
            background: linear-gradient(135deg, #f8f9fa, #e9ecef);
            border-radius: 12px;
            padding: 30px;
            box-shadow: 0 10px 30px rgba(29, 53, 87, 0.2);
            margin-bottom: 30px;
        }
        
        .payment-amount {
            font-size: 2.5rem;
            font-weight: 700;
            color: #1d3557;
            text-align: center;
            margin: 20px 0;
        }
        
        .info-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
            gap: 20px;
            margin-bottom: 25px;
        }
        
        .info-item {
            background: white;
            padding: 15px;
            border-radius: 8px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.05);
        }
        
        .info-item strong {
            color: #1d3557;
            display: block;
            margin-bottom: 5px;
            font-size: 0.9rem;
        }
        
        .info-item span {
            color: #457b9d;
            font-size: 1.1rem;
            font-weight: 500;
        }
        
        .btn-primary {
            background: linear-gradient(135deg, #1d3557, #457b9d);
            border: none;
            border-radius: 8px;
            padding: 12px 30px;
            font-weight: 500;
            transition: all 0.3s ease;
            width: 100%;
            margin-top: 15px;
        }
        
        .btn-primary:hover {
            background: linear-gradient(135deg, #457b9d, #1d3557);
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(29, 53, 87, 0.3);
        }
        
        .btn-success {
            background: linear-gradient(135deg, #2a9d8f, #264653);
            border: none;
            border-radius: 8px;
            padding: 12px 30px;
            font-weight: 500;
            transition: all 0.3s ease;
        }
        
        .btn-success:hover {
            background: linear-gradient(135deg, #264653, #2a9d8f);
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(42, 157, 143, 0.3);
        }
        
        .btn-warning {
            background: linear-gradient(135deg, #e9c46a, #f4a261);
            border: none;
            border-radius: 8px;
            padding: 12px 30px;
            font-weight: 500;
            transition: all 0.3s ease;
            color: white;
        }
        
        .btn-warning:hover {
            background: linear-gradient(135deg, #f4a261, #e76f51);
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(244, 162, 97, 0.3);
            color: white;
        }
        
        .modal-content {
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 10px 30px rgba(0,0,0,0.2);
        }
        
        .modal-header {
            background: linear-gradient(135deg, #1d3557, #457b9d);
            color: white;
            border: none;
            padding: 20px;
        }
        
        .modal-body {
            padding: 25px;
        }
        
        .modal-footer {
            border: none;
            padding: 20px;
            background: #f8f9fa;
        }
        
        .completion-section {
            background: linear-gradient(135deg, #f8f9fa, #e9ecef);
            border-radius: 12px;
            padding: 25px;
            margin-top: 30px;
            border-left: 4px solid #2a9d8f;
        }
        
        @media (max-width: 768px) {
            .info-grid {
                grid-template-columns: 1fr;
            }
            
            .payment-header {
                padding: 20px 0;
            }
            
            .payment-card {
                padding: 20px;
            }
        }
    </style>
</head>
<body>
<jsp:include page="header.jsp" />

<div class="payment-header">
    <div class="container text-center">
        <h1 class="display-5 fw-bold">Payment</h1>
        <p class="lead">Complete your rental payment</p>
    </div>
</div>

<div class="container mt-4">
    <div class="payment-card">
        <h2 class="text-center mb-4">Rental Summary</h2>
        
        <div class="info-grid">
            <div class="info-item">
                <strong>Vehicle Model</strong>
                <span><%= vehicle.getModel() %></span>
            </div>
            <div class="info-item">
                <strong>Rental Duration</strong>
                <span><%= rentalInfo.getRideDuration() %> days (<%= totalHours %> hours)</span>
            </div>
            <div class="info-item">
                <strong>Pick-up Location</strong>
                <span><%= rentalInfo.getStartLocation().getName() %></span>
            </div>
            <div class="info-item">
                <strong>Drop-off Location</strong>
                <span><%= rentalInfo.getEndLocation().getName() %></span>
            </div>
        </div>
        
        <div class="payment-amount">
            Total Amount: <%= paymentAmount %> KM
        </div>
        
        <div class="text-center">
            <button type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#paymentModal">
                Complete Payment
            </button>
        </div>
    </div>

<div class="modal fade" id="paymentModal" tabindex="-1" aria-labelledby="paymentModalLabel" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="paymentModalLabel">Complete Payment</h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <div class="mb-4 text-center">
                    <h4>Payment Amount: <span class="text-primary"><%= paymentAmount %> €</span></h4>
                    <p class="text-muted">Rental duration: <%= totalHours %> hours</p>
                </div>
                
                <form id="paymentForm">
                    <div class="mb-3">
                        <label class="form-label">Card Number</label>
                        <input type="text" class="form-control" placeholder="4242 4242 4242 4242" required>
                    </div>
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label class="form-label">Expiration Date</label>
                            <input type="text" class="form-control" placeholder="MM/YY" required>
                        </div>
                        <div class="col-md-6 mb-3">
                            <label class="form-label">CVV</label>
                            <input type="text" class="form-control" placeholder="123" required>
                        </div>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Card type</label>
                        <div class="card-type-dropdown">
                        	<select class="form-control" required>
                        		<option value="" selected disabled>Select your card type</option>
                        		<option value="visa">VISA</option>
                        		<option value="mastercard">MASTERCARD</option>
                        	</select>
                        </div>
                        
                    </div>
                </form>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                <button type="button" class="btn btn-success" id="completePaymentBtn">Complete Payment</button>
            </div>
        </div>
    </div>
</div>

<div class="modal fade" id="successModal" tabindex="-1" aria-labelledby="successModalLabel" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
            <div class="modal-header bg-success text-white">
                <h5 class="modal-title" id="successModalLabel">Payment Successful</h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body text-center">
                <div class="mb-4">
                    <svg xmlns="http://www.w3.org/2000/svg" width="64" height="64" fill="currentColor" class="bi bi-check-circle-fill text-success" viewBox="0 0 16 16">
                        <path d="M16 8A8 8 0 1 1 0 8a8 8 0 0 1 16 0zm-3.97-3.03a.75.75 0 0 0-1.08.022L7.477 9.417 5.384 7.323a.75.75 0 0 0-1.06 1.06L6.97 11.03a.75.75 0 0 0 1.079-.02l3.992-4.99a.75.75 0 0 0-.01-1.05z"/>
                    </svg>
                </div>
                <h4>Thank you for your payment!</h4>
                <p>CONFIMED!</p>
                <div class="mt-3 p-3 bg-light rounded">
                    <p class="mb-1"><strong>Amount Paid:</strong> <%= paymentAmount %> KM</p>
                    <p class="mb-1"><strong>Rental Duration:</strong> <%= totalHours %> hours</p>
                    <p class="mb-0"><strong>Vehicle:</strong> <%= vehicle.getModel() %></p>
                </div>
            </div>
            <div class="modal-footer">
                <a href="MainController?action=dashboard" class="btn btn-primary">Return to Dashboard</a>
            </div>
        </div>
    </div>
</div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    document.getElementById('completePaymentBtn').addEventListener('click', function() {
        const form = document.getElementById('paymentForm');
        const inputs = form.querySelectorAll('input[required]');
        let valid = true;
        
        inputs.forEach(input => {
            if (!input.value.trim()) {
                valid = false;
                input.classList.add('is-invalid');
            } else {
                input.classList.remove('is-invalid');
            }
        });
        
        if (valid) {
           
            const paymentModal = bootstrap.Modal.getInstance(document.getElementById('paymentModal'));
            paymentModal.hide();
        
            setTimeout(function() {
                const successModal = new bootstrap.Modal(document.getElementById('successModal'));
                successModal.show();
            }, 500);
        }
    });
</script>

<jsp:include page="footer.jsp" />
</body>
</html>