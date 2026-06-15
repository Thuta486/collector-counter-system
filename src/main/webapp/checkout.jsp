<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page import="java.util.*"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="model.*"%>
<%@page import="dao.*"%>
<%@page import="util.*"%>

<%
DecimalFormat dcf = new DecimalFormat("#.##");
request.setAttribute("dcf", dcf);
People user = (People) request.getSession().getAttribute("customer_user");
People auth = (People) request.getSession().getAttribute("customer" + user.getPeople_id());
if (auth != null) {
	request.setAttribute("person", auth);
}
ArrayList<Cart> cart_list = (ArrayList<Cart>) session.getAttribute("cart-list");
List<Cart> cartProduct = null;
if (cart_list != null) {
	int cartListSize = cart_list.size();
	request.setAttribute("cartListSize", cartListSize);
}
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Check out Page</title>
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css" />

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">

<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>

<link rel="stylesheet"
	href="https://fonts.googleapis.com/css2?family=Poppins:ital,wght@0,400;0,700;1,400&display=swap">


<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.8.1/font/bootstrap-icons.css"
	rel="stylesheet">

<style>
body {
	width: 100%;
}

body, h1, h2, h3, h4, h5, h6, p, a, ul, ol, li, input, textarea, button
	{
	font-family: 'Poppins', sans-serif;
	font-size: 15px;
}

.footer {
	position: fixed;
	bottom: 0;
	width: 100%;
	background-color: #f5f5f5;
	padding: 10px 0;
	text-align: center;
}

.icon-cart {
	display: inline-block;
}

.custom-icon {
	font-size: 20px;
}

.icon-cart span {
	position: relative;
	top: -25px;
	left: 20px;
	display: flex;
	justify-content: center;
	align-items: center;
	background-color: red;
	color: white;
	height: 20px;
	width: 20px;
	border-radius: 50%;
	font-size: 12px;
	border: 3px solid black;
}

.cart-circle {
	border: solid 4px blue;
}

.custom-bg {
	background-color: #f0f0f0;
}

.card {
	margin-top: 20px;
}

.container {
	margin-top: 20px; /* Adjust as needed */
}

.card .form-group.card {
	border: none;
	border-radius: 0; /* Remove border-radius if not needed */
	box-shadow: none; /* Remove box-shadow if not needed */
}

.card .icon-relative .fas, .card .icon-relative .far {
	position: absolute;
	top: 70%;
	transform: translateY(-50%);
	left: -25px;
	font-size: 20px;
	color: #555555;
}

.form-control::placeholder {
	text-align: center;
	line-height: normal;
}
</style>
</head>
<body>
	<div class="sticky-top">
		<nav class="navbar navbar-expand-lg bg-body-tertiary">
			<div class="container-fluid" style="background-color: gold;">
				<a class="navbar-brand" href="#"> <img
					src="${pageContext.request.contextPath}/mymart.jpg" alt="Logo"
					width="80" height="80"
					style="border-radius: 60px; font-size: 20px; font-weight: bold;"
					class="d-inline-block align-text-middle"> <span
					style="font-size: 20px; font-weight: bold;">MyMart</span>
				</a>
				<button class="navbar-toggler" type="button"
					data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent"
					aria-controls="navbarSupportedContent" aria-expanded="false"
					aria-label="Toggle navigation">
					<span class="navbar-toggler-icon"></span>
				</button>

				<div class="collapse navbar-collapse" id="navbarSupportedContent">
					<ul class="navbar-nav mx-auto mb-2 mb-lg-0">

					</ul>
					<div class="ml-auto">
						<ul class="navbar-nav d-flex">

							<%
							int cartSize = (cart_list != null) ? cart_list.size() : 0;
							if (cart_list != null) {
							%>
							<li class="nav-item icon-cart pt-4 pe-3"><a class="nav-link"
								href="cart.jsp"><i class="bi bi-cart custom-icon"></i><span><%=cartSize%></span>
							</a></li>

							<%
							} else {
							%>
							<li class="nav-item icon-cart pt-4 pe-3"><a class="nav-link"
								href="cart.jsp"><i class="bi bi-cart custom-icon"></i><span><%=cartSize%></span>
							</a></li>
							<%
							}
							%>

							<li class="nav-item pt-4"><a class="nav-link"
								aria-current="page"
								href="${pageContext.request.contextPath}/SearchMyOrderController?customer_id=<%= auth.getPeople_id()%>">MyOrder</a></li>
							<li class="nav-item pt-4"><a class="nav-link active"
								aria-current="page" href="customer.jsp">Home</a></li>
							<li class="nav-item pt-4"><a class="nav-link disabled"
								aria-current="page"><%=auth.getName()%></a></li>
							<li class="nav-item pt-4"><a class="nav-link"
								href="${pageContext.request.contextPath}/ItemController?action=logout">Logout</a></li>
						</ul>
					</div>
				</div>
			</div>
		</nav>
	</div>
	<div class="container mb-5">
		<div class="row justify-content-center">
			<!-- Payment Container -->
			<div class="col-md-6">
				<div class="card">
					<div class="card-body">
						<div class="container px-3 py-3">
							<h4 class="card-title">Payment Details</h4>
							<hr>

							<!-- Payment Form -->
							<form class="form" action="CheckOutController" method="POST"
								class="form-inline">
								<div class="form-group card space icon-relative">
									<label class="label">Card holder:</label> <input type="text"
										class="form-control" placeholder="Coding Market" required>
									<i class="fas fa-user"></i>
								</div>

								<div class="form-group card space icon-relative">
									<label class="label">Card number:</label> <input type="text"
										class="form-control" id="cardNumberInput"
										data-mask="0000 0000 0000 0000" placeholder="Card Number"
										required> <i class="far fa-credit-card"></i>
								</div>

								<div class="form-group card space icon-relative">
									<label class="label">Expiry date:</label> <input type="text"
										class="form-control" id="expiryDateInput" name="expiry-data"
										placeholder="00 / 00" required> <i
										class="far fa-calendar-alt"></i>
								</div>

								<div class="form-group card space icon-relative">
									<label class="label">CVC:</label> <input type="text"
										class="form-control" id="cvcInput" data-mask="000"
										placeholder="000" required> <i class="fas fa-lock"></i>
								</div>
								<div
									class="card-footer text-center d-flex justify-content-center">

									<input type="hidden" name="pickupTime"
										value="${requestScope.service_id}" /> <input type="hidden"
										name="service_charges" value="${requestScope.service_charges}" />
									<input type="hidden" name="total"
										value="${requestScope.total_price}" />
									<button type="submit" class="btn btn-success">Order</button>
								</div>
							</form>
						</div>
					</div>
				</div>
			</div>

			<!-- Order Details Container -->
			<div class="col-md-6">
				<div class="card">
					<div class="card-body">
						<div class="container px-3 py-3">
							<h4>Order Details</h4>
							<hr>
							<table class="table table-borderless">
								<tr>
									<td>Total Item</td>
									<td>${cartListSize}</td>
								</tr>
								<tr>
									<td>Total Price</td>
									<td>${dcf.format(total_price)}</td>
								</tr>
								<tr>
									<td>Service Fees for ${pickup_time}</td>
									<td>${dcf.format(service_charges)}</td>
								</tr>
								<tr>
									<td><h5>Total Amount</h5></td>
									<td><h5>${dcf.format(total_price + service_charges)}</h5></td>
								</tr>
							</table>
							<div
								class="card-footer text-center d-flex justify-content-center">
								<a onclick="goBack()" class="btn btn-sm btn-primary">Go Back</a>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<footer class="container-fluid pt-4"
		style="border: 3px solid gold; background-color: gold;">
		<div class="row justify-content-center" style="margin-bottom: 50px;">
			<div class="col-md-6 mt-4">
				<!-- About Us Card -->
				<div class="card h-100 custom-bg">
					<div class="card-body">
						<h5 class="card-title" style="font-size: 18px; font-weight: bold;">About
							Us</h5>
						<p class="card-text">Welcome to MyMart Store, your one-stop
							destination for all your shopping needs! Established in 2022, We
							have been serving customers with top-quality products and
							excellent service for over 1 years.</p>
					</div>
				</div>
			</div>
			<div class="col-md-6 mt-4">
				<!-- Contact Info Card -->
				<div class="card h-100 custom-bg">
					<div class="card-body">
						<h5 class="card-title" style="font-size: 18px; font-weight: bold;">Contact
							Info</h5>
						<ul class="nav flex-column">
							<li class="nav-item mb-2"><a href="#"
								class="nav-link p-0 text-muted"><i class="bi bi-geo-alt"></i>
									Ba Yint Naung Road, Yangon, NorthDagon</a></li>
							<li class="nav-item mb-2"><a href="#"
								class="nav-link p-0 text-muted"><i class="bi bi-telephone"></i>
									+95 45178239 , +95 45178239</a></li>
							<li class="nav-item mb-2"><a href="#"
								class="nav-link p-0 text-muted"><i class="bi bi-envelope"></i>
									MyMart@gmail.com</a></li>
						</ul>
						<div class="d-flex justify-content-center">
							<a class="link-dark me-3" href="#"
								style="border: 3px solid black; padding: 6px 9px 6px 9px; border-radius: 10px;"><i
								class="bi bi-twitter"></i></a> <a class="link-dark me-3" href="#"
								style="border: 3px solid black; padding: 6px 9px 6px 9px; border-radius: 10px;"><i
								class="bi bi-instagram"></i></a> <a class="link-dark me-3" href="#"
								style="border: 3px solid black; padding: 6px 9px 6px 9px; border-radius: 10px;"><i
								class="bi bi-facebook"></i></a>
						</div>
					</div>
				</div>
			</div>
		</div>
		<!-- end of row  -->

	</footer>

	<div class="container-fluid" style="background: #181818;">
		<div class="row">
			<div class="col text-center" style="margin-bottom: 10px;">
				<p class="mb-0" style="color: white; margin-top: 8px;">
					&copy; 2024 MyMart Store. All rights reserved.
					<!-- Add mb-0 class to remove bottom margin -->
			</div>
		</div>
	</div>


	<!-- Bootstrap JS and jQuery (required for Bootstrap) -->
	<script
		src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
	<script
		src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.16.0/umd/popper.min.js"></script>
	<script
		src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
	<script>
		document.getElementById('cardNumberInput').addEventListener('input',
				function(e) {
					this.value = this.value.replace(/[^0-9]/g, ''); // Allow only numeric characters
				});
		document.getElementById('expiryDateInput').addEventListener('input',
				function(e) {
					this.value = this.value.replace(/[^0-9]/g, ''); // Allow only numeric characters
				});

		document.getElementById('cvcInput').addEventListener('input',
				function(e) {
					this.value = this.value.replace(/[^0-9]/g, ''); // Allow only numeric characters
				});
		$("input[name='expiry-data']").mask("00 / 00");

		function goBack() {
			window.history.back();
		}
	</script>
</body>
</html>
