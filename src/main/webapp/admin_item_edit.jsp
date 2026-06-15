<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page import="java.text.DecimalFormat"%>
<%@ page import="java.util.*"%>

<%@page import="dao.*"%>
<%@page import="model.*"%>
<%
DecimalFormat dcf = new DecimalFormat("#.##");
request.setAttribute("dcf", dcf);

People user = (People) request.getSession().getAttribute("admin_user");
People auth = (People) request.getSession().getAttribute("admin" + user.getPeople_id());
if (auth != null) {
	request.setAttribute("person", auth);
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Admin Item Edit</title>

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
@charset "ISO-8859-1";

body {
	width: 100%;
}

body, h1, h2, h3, h4, h5, h6, p, a, ul, ol, li, input, textarea, button
	{
	font-family: 'Poppins', sans-serif;
	font-size: 15px;
}

.navbar {
	background-color: blue;
}

.item_container {
	border: 3px solid cyan;
	margin: 10px;
	border-radius: 20px;
	height: 500px;
	background: transparent;
	box-shadow: inset -2px -2px 2px rgba(255, 255, 255, .2), inset 2px 5px
		15px rgba(0, 0, 0, .5);
	text-align: center;
}

.allItem_container {
	border: 5px solid red;
	display: flex;
	flex-wrap: wrap;
	justify-content: center; /* Horizontally center images */
	align-items: flex-start;
	margin: 5px;

	/* Align images to the top */
}

.item_images {
	width: 100%;
	max-width: 180px;
	max-height: 200px;
	object-fit: cover;
	/* margin: 10px; */
}

.itemdata_container {
	padding: 0px;
	border: 3px solid black;
	height: auto;
}

.btn_group {
	height: 45px;
	border: 3px solid green;
}

.image_container {
	border: 3px solid orange;
	overflow: hidden;
	width: 220px;
	height: 200px;
	object-fit: cover;
	border-radius: 20px;
}

.itemdata {
	width: auto;
	height: auto;
	color: black;
}

.itemdata_container input[type="file"] {
	margin: auto; /* not working*/
	width: 195px;
}

.itemdata_container input[type="text"] {
	width: 100px;
}

.footer {
	position: fixed;
	bottom: 0;
	width: 100%;
	background-color: #f5f5f5; /* Choose your desired background color */
	padding: 10px 0; /* Adjust padding as needed */
	text-align: center;
}

input[type="search"]::-webkit-search-cancel-button {
	-webkit-appearance: none;
}

.input-group-text {
	cursor: pointer;
}

.input-group-text:hover {
	background-color: rgba(0, 0, 0, 0.1);
}

.item_form {
	display: flex;
	flex-wrap: wrap;
	justify-content: center; /* Horizontally center images */
	align-items: flex-start;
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
					<div class="ms-auto me-3">
						<!-- Use ms-auto for margin-start and me-3 for margin-end -->
						<ul class="navbar-nav">
							<li class="nav-item"><a class="nav-link active"
								aria-current="page" href="admin.jsp">Home</a></li>
							<li class="nav-item"><a class="nav-link disabled"
								aria-current="page">${person.getName()}</a></li>
							<li class="nav-item"><a class="nav-link"
								href="${pageContext.request.contextPath}/ItemController?action=list">Logout</a></li>
						</ul>
					</div>
				</div>
			</div>
		</nav>
	</div>

	<div class="text-center">
		<h4 style="font-size: 25px; font-weight: bold;">${CONDITIONSTATUS}</h4>
	</div>
	<div class="container">
		<div class="row justify-content-center">
			<div class="col-md-6">
				<div class="card mb-4" style="border: 4px solid gold;">
					<div class="card-body">
						<form
							action="${pageContext.request.contextPath}/ItemController?item_id=${itemlist.item_id}"
							method="post">
							<div class="container-fluid item_form">
								<div class="card"
									style="width: 18rem; background-color: #f8f9fa;">
									<img class="card-img-top"
										src="${pageContext.request.contextPath}/ItemImages/${itemlist.getImage()}"
										alt="Card image cap">
									<div class="card-body">
										<h5 class="card-title">Choose Other Image</h5>
										<input type="file" id="fileInput" name="fileInput"
											accept="ItemImages/*" onchange="updateFileName(this)"><br>
										<div class="form-group">
											<label for="item_name">Name</label> <input type="text"
												class="form-control" id="item_name" name="item_name"
												value="${itemlist.getItem_name()}">
										</div>
										<div class="form-group">
											<label for="price">Price</label> <input type="text"
												class="form-control" id="price" name="price"
												value="${dcf.format(itemlist.getPrice())}">
										</div>
										<div class="form-group">
											<label for="stock_quantity">Quantity</label> <input
												type="text" class="form-control" id="stock_quantity"
												name="stock_quantity"
												value="${itemlist.getStock_quantity()}">
										</div>
										<div class="form-group">
											<label for="expired_date">Exp-Date</label> <input type="text"
												class="form-control" id="expired_date" name="expired_date"
												value="${itemlist.getExpired_date()}">
										</div>
										<input type="hidden" name="category_id"
											value="${itemlist.getCategory_id()}"> <input
											type="hidden" name="original_image"
											value="${itemlist.getImage()}"> <input type="hidden"
											id="fileNameHidden" name="fileNameHidden">
										<div class="d-flex justify-content-center mt-5">
											<button type="submit" class="btn btn-primary">Update</button>
										</div>
									</div>
								</div>
							</div>
						</form>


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

</body>

<script>
	function updateFileName(input) {
		var fileName = input.value.split('\\').pop(); // Get the file name from the full path
		document.getElementById('fileNameHidden').value = fileName;
	}
</script>

</html>