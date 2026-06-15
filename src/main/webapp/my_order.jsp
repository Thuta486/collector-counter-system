<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@page import="java.text.DecimalFormat"%>
<%@ page import="javax.servlet.jsp.JspException"%>
<%@page import="model.*"%>
<%@page import="java.util.*"%>
<%@page import="dao.*"%>
<%
DecimalFormat dcf = new DecimalFormat("#.##");
request.setAttribute("dcf", dcf);

People user = (People) request.getSession().getAttribute("customer_user");
People auth = (People) request.getSession().getAttribute("customer" + user.getPeople_id());
if (auth != null) {
	request.setAttribute("person", auth);
}
ArrayList<Cart> cart_list = (ArrayList<Cart>) session.getAttribute("cart-list");
if (cart_list != null) {
	request.setAttribute("cart_list", cart_list);
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">


<link rel="stylesheet"
	href="https://fonts.googleapis.com/css2?family=Poppins:ital,wght@0,400;0,700;1,400&display=swap">

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.2.1/css/all.min.css"
	integrity="sha512-MV7K8+y+gLIBoVD59lQIYicR65iaqukzvf/nwasF0nqhPay5w/9lJmVM2hMDcnK1OnMGCdVK+iQrJ7lzPJQd1w=="
	crossorigin="anonymous" referrerpolicy="no-referrer" />

<!-- icon -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.8.1/font/bootstrap-icons.css"
	rel="stylesheet">

<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
<!-- Include Bootstrap JS -->
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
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
	background-color: #f5f5f5; /* Choose your desired background color */
	padding: 10px 0; /* Adjust padding as needed */
	text-align: center;
}

.container {
	padding: 20px;
	border-radius: 10px;
	margin-top: 10px;
	margin-bottom: 30px;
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
</style>
<title>My Order Page</title>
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
	<c:choose>
		<c:when test="${empty order}">
			<div class="text-center no-records mb-3"
				style="height: 500px; display: flex; align-items: center; justify-content: center; text-align: center; border: 4px solid gold;">
				There is no order yet.<a href="customer.jsp">Go To Home Page</a>
			</div>
		</c:when>
		<c:otherwise>

			<h2 class="text-center mt-5"
				style="font-size: 30px; font-weight: bold;">My Orders Table</h2>
			<table class="table table-striped acceptedOrderTable">
				<thead>
					<tr>
						<th scope="col">Order Time</th>
						<th scope="col">Pickup Time</th>
						<th scope="col">Charges Fees</th>
						<th scope="col">Total Price</th>
						<th scope="col">Total Cost</th>
						<th scope="col">Details</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach items="${order}" var="order">
						<tr>
							<td>${order.getOrder_date()}</td>
							<td>${order.getPickup_time()}</td>
							<td>${dcf.format(order.getCharges_fees())}</td>
							<td>${dcf.format(order.getTotal_price())}</td>
							<td>${dcf.format(order.getCharges_fees() + order.getTotal_price())}</td>
							<td><a
								href="OrderDetailsController?order_id=${order.getOrder_id()}"
								class="btn btn-sm btn-secondary">View Details</a></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
			<div class="d-flex justify-content-center mb-5">
				<a href="customer.jsp" class="btn btn-sm btn-primary">Back To
					Home</a>
			</div>
		</c:otherwise>
	</c:choose>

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
</body>
</html>