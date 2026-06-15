<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="java.util.*"%>

<%@page import="dao.*"%>
<%@page import="model.*"%>

<%
People user = (People) request.getSession().getAttribute("admin_user");
People auth = (People) request.getSession().getAttribute("admin" + user.getPeople_id());
if (auth != null) {
	request.setAttribute("person", auth);
}
CategoryDAO categoryDAO = new CategoryDAO();

List<Category> categories = categoryDAO.getAllCategories();
request.setAttribute("categories", categories);
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">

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
<title>Admin Item Add</title>

<style>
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

.footer {
	position: fixed;
	bottom: 0;
	width: 100%;
	background-color: #f5f5f5; /* Choose your desired background color */
	padding: 10px 0; /* Adjust padding as needed */
	text-align: center;
}

.my-form-container {
	background-color: #f0f0f0;
	padding: 20px;
	border-radius: 10px;
	margin-top: 10px;
	margin-bottom: 30px;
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
					src="${pageContext.request.contextPath}/mymart.jpg"
					alt="Logo" width="80" height="80"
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


	<div class="container">
		<div class="row justify-content-center">
			<div class="col-md-6 my-form-container">
				<form action="AddNewItemController" method="POST">
					<div class="form-group">
						<label>Item Name</label> <input type="text" placeholder="Fish"
							class="form-control" name="item_name" required />
					</div>
					<div class="form-group">
						<label>Price</label> <input type="text" placeholder="3000"
							class="form-control" name="price" required />
					</div>
					<div class="form-group">
						<label>Stock Quantity </label> <input type="text" placeholder="15"
							class="form-control" name="stock_quantity" required />
					</div>

					<div class="form-group">
						<label>Expired Date</label> <input type="text"
							placeholder="2024-03-31" class="form-control" name="expired_date" />
					</div>
					<div class="form-group">
						<label>Category</label> <select class="form-control"
							name="category_id">
							<c:forEach var="category" items="${categories}">
								<option value="${category.getCategory_id()}">${category.getCategory_name()}</option>
							</c:forEach>
						</select>
					</div>
					<br>
					<div class="form-group">
						<input type="file" name="image" accept="ItemImages/*"
							onchange="updateFileName(this)">
					</div>
					<input type="hidden" id="fileNameHidden" name="fileNameHidden">
					<div class="d-flex justify-content-center">
						<button type="submit" class="btn btn-primary">Add</button>
					</div>
				</form>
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
	<script>
		function updateFileName(input) {
			var fileName = input.value.split('\\').pop(); // Get the file name from the full path
			document.getElementById('fileNameHidden').value = fileName;
		}
	</script>
</body>
</html>