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

	ItemDAO itemDAO = new ItemDAO(DBConnection.openConnection());
	cartProduct = itemDAO.getCartProducts(cart_list);
	float total = itemDAO.getTotalCartPrice(cart_list);
	request.setAttribute("total", total);
	request.setAttribute("cartProduct", cart_list);
}
%>





<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">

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


<title>Cart Page</title>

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

.table tbody td {
	vertical-align: middle;
}

.btn-incre, .btn-decre {
	box-shadow: none;
	font-size: 25px;
}

.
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
	<%
	if (cart_list != null && cart_list.size() > 0) {
	%>
	<div class="container my-3">

		<div class="text-center">
			<h4 style="font-size: 25px; font-weight: bold;">${CARTINFO}</h4>
		</div>

		<div class="d-flex flex-wrap align-items-center py-3">
			<h4 class="me-3 mb-3 mb-md-0" style="font-size: 25px; font-weight: bold;">Total Price: ${(total > 0) ? dcf.format(total) : 0}Ks</h4>
		</div>


		<table class="table table-light">
			<thead>
				<tr>
					<th scope="col">Image</th>
					<th scope="col">Name</th>
					<th scope="col">Price</th>
					<th scope="col">Quantity</th>
					<th scope="col">Cancel</th>
				</tr>
			</thead>
			<tbody>
				<%
				if (cart_list != null) {
					for (Cart c : cartProduct) {
				%>
				<tr>
					<td><img class="cart_image_container"
						src="${pageContext.request.contextPath}/ItemImages/<%=c.getImage()%>"
						alt="Photo" class="cart_images" style="width: 50px; height: 50px;"></td>
					<td><%=c.getItem_name()%></td>
					<td><%=dcf.format(c.getPrice())%></td>
					<td><input type="hidden" name="id" value="<%=c.getItem_id()%>"
						class="form-input">
						<div class="form-group d-flex justify-content-between">
							<a class="btn bnt-sm btn-decre"
								href="CartQuantityController?action=dec&item_id=<%=c.getItem_id()%>">
								<i class="fas fa-minus-square"></i>
							</a> <input type="text" name="quantity" class="form-control"
								value="<%=c.getQuantity()%>" readonly style="width: 50px;"
								style="margin: auto;"> <a class="btn btn-sm btn-incre"
								href="CartQuantityController?action=inc&item_id=<%=c.getItem_id()%>">
								<i class="fas fa-plus-square"></i>
							</a>
						</div></td>

					<td><a
						href="CartItemRemoveController?item_id=<%=c.getItem_id()%>"
						class="btn btn-sm btn-danger">Remove</a></td>
				</tr>
				<%
				}
				}
				%>

			</tbody>
		</table>

		<div class="container">
			<form action="CartController" method="POST" class="row g-3">
				<input type="hidden" name="total" value="${total}"
					class="form-input">

				<div class="col-md-1">
					<label for="pickupTime" class="form-label text-end">Pickup
						after:</label>
				</div>
				<div class="col-md-2">
					<select class="form-select" aria-label="Default select example"
						id="pickupTime" name="pickupTime" required>
						<option value="1">30min</option>
						<option value="2">45min</option>
						<option value="3">1hr</option>
						<option value="4">1hr 30min</option>
						<option value="5">2hr</option>
					</select>
				</div>
				<div class="col-md-9 text-end">
					<button type="button" class="btn btn-secondary"
						onclick="window.location.href='customer.jsp'">Continue
						Adding products</button>

					<button type="submit" class="btn btn-primary">Check Out</button>
				</div>
			</form>
		</div>
	</div>
	<%
	} else {
	%>

	<div class="text-center mb-2"
		style="height: 500px; display: flex; flex-direction: column; justify-content: center; align-items: center; border: 4px solid gold; font-size: 25px; font-weight: bold;">
		<span>Your Cart is empty. Please add items to cart.</span> <a
			href="customer.jsp">Go To Home Page</a>
	</div>
	<%
	}
	%>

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