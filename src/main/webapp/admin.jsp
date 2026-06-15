<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@page import="java.text.DecimalFormat"%>

<%@ page import="java.util.List"%>
<%@ page import="java.io.*"%>
<%@ page import="dao.*"%>
<%@ page import="model.*"%>


<%
DecimalFormat dcf = new DecimalFormat("#.##");
request.setAttribute("dcf", dcf);

People user = (People) request.getSession().getAttribute("admin_user");
People auth = (People) request.getSession().getAttribute("admin" + user.getPeople_id());
if (auth != null) {
	request.setAttribute("person", auth);
}
ItemDAO itemDAO = new ItemDAO();
CategoryDAO categoryDAO = new CategoryDAO();

List<Item> itemList = itemDAO.getAllItem();
request.setAttribute("itemlist", itemList);

List<Category> categories = categoryDAO.getAllCategories();
request.setAttribute("categories", categories);
%>

<!DOCTYPE html>
<html>
<head>

<meta name="viewport" content="width=device-width, initial-scale=1.0"
	charset="ISO-8859-1">
<title>Admin Page</title>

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

<link rel="stylesheet" href="https://www.w3schools.com/w3css/4/w3.css">

<!-- admin page css -->
<%-- <link rel="stylesheet"
	href="${pageContext.request.contextPath}/CSS/admin_style.css">

<!-- admin page javascript -->
<script
	src="${pageContext.request.contextPath}/JavaScript/admin_javascript.js"></script> --%>


<!-- Include jQuery -->
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
<!-- Include Bootstrap JS -->
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>


<script src="/docs/5.2/dist/js/bootstrap.bundle.min.js"
	integrity="sha384-kenU1KFdBIe4zVF0s0G1M5b4hcpxyD9F7jL+jjXkk+Q2h455rYXK/7HAuoJl+0I4"
	crossorigin="anonymous"></script>

<style>
body {
	width: 100%;
}

body, h1, h2, h3, h4, h5, h6, p, a, ul, ol, li, input, textarea, button
	{
	font-family: 'Poppins', sans-serif;
	font-size: 15px;
}

.item_container {
	margin: 10px;
	border-radius: 20px;
	height: 355px;
	background: transparent;
	box-shadow: inset -2px -2px 2px rgba(255, 255, 255, .2), inset 2px 5px
		15px rgba(0, 0, 0, .5);
}

.allItem_container {
	display: flex;
	flex-wrap: wrap;
	justify-content: center;
	align-items: flex-start;
	margin: 5px;
}

.item_images {
	width: 100%;
	max-width: 180px;
	max-height: 200px;
	object-fit: cover;
}

.itemdata_container {
	padding: 0px;
	margin-left: 5px;
}

.btn_group {
	height: 45px;
}

.image_container {
	border: 3px solid gold;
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
	height: auto;
}

.footer {
	position: fixed;
	bottom: 0;
	width: 100%;
	background-color: #f5f5f5;
	padding: 10px 0;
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

.float-card {
	width: 300px;
	border: 3px solid gold;
	margin: auto;
}
</style>

<script>

document.addEventListener("DOMContentLoaded", function() {
    // Get the container holding all item containers
    let allItemContainer = document.querySelector('.allItem_container');

    // Add event listener to the container
    allItemContainer.addEventListener('click', function(event) {
        // Check if the clicked element is a button with id 'add' or 'sub'
        if (event.target.id === 'add') {
            // Get the input field associated with the clicked button
            let qtyInput = event.target.parentNode.querySelector('.quantityinput');
            // Get the stock quantity associated with the item
            let stockQuantity = parseInt(qtyInput.dataset.stockQuantity);

            // Increment the value if it doesn't exceed the stock quantity
            if (parseInt(qtyInput.value) < stockQuantity) {
                qtyInput.value = parseInt(qtyInput.value) + 1;
            } else {
                alert('Cannot add more. Stock quantity exceeded.');
            }
        } else if (event.target.id === 'sub') {
            // Get the input field associated with the clicked button
            let qtyInput = event.target.parentNode.querySelector('.quantityinput');
            // Decrement the value if it's greater than 0
            if (qtyInput.value > 0) {
                qtyInput.value = parseInt(qtyInput.value) - 1;
            }
        }
    });

    const dropdownItems = document.querySelectorAll('.dropdown-item');
    const dropdownButton = document.getElementById('dropdownMenuButton');
    const allItemContainers = document.querySelectorAll('.item_container');
    const searchInput = document.getElementById('search-item');
    const searchButton = document.getElementById('search-button');
    const clearButton = document.getElementById('clear-button');

    let selectedCategory = 'all';
    let searchValue = '';

    const filterItems = () => {
        searchValue = searchInput.value.trim().toUpperCase();

        allItemContainers.forEach(function(container) {
            const category = container.getAttribute('data-category');

            if (selectedCategory === 'all' || category === selectedCategory) {
                const itemName = container.querySelector('.itemdata').textContent.toUpperCase();
                if (itemName.includes(searchValue)) {
                    container.style.display = 'block';
                } else {
                    container.style.display = 'none';
                }
            } else {
                container.style.display = 'none';
            }
        });

        const noResultsMessage = document.getElementById('no-results-message');
        const itemsFound = [...allItemContainers].some(container => container.style.display !== 'none');
        if (!itemsFound) {
            noResultsMessage.style.display = 'block';
        } else {
            noResultsMessage.style.display = 'none';
        }
    };

    dropdownItems.forEach(function(item) {
        item.addEventListener('click', function(event) {
            event.preventDefault();

            const categoryId = item.getAttribute('data-category-id');

            selectedCategory = categoryId;

            dropdownButton.textContent = item.textContent.trim();

            // Clear the search input when changing categories
            searchInput.value = '';
            filterItems();
        });
    });

    searchButton.addEventListener('click', function(event) {
        event.preventDefault();
        filterItems();
    });

    clearButton.addEventListener('click', function(event) { // Add this function
        event.preventDefault();
        searchInput.value = ''; // Clear the search input
        filterItems();
    });

    searchInput.addEventListener('keypress', function(event) {
        if (event.key === 'Enter') {
            event.preventDefault();
            filterItems();
        }
    });

    // Show float box when "Add New Category" is clicked
    $('#addNewCategoryBtn').on('click', function() {
        $('#addCategoryFloatBox').show();
    });

    // Handle adding new category
    $('#addCategoryBtn').on('click', function() {
        // Get the category name from the input field
        var categoryName = $('#categoryName').val();

        // Add your logic to save the new category, e.g., make an AJAX request to the server

        // For now, just hide the float box
        $('#addCategoryFloatBox').hide();
    });
});

</script>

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
						<!-- Change me-auto to mx-auto -->
						<li class="nav-item dropdown"><a
							class="nav-link dropdown-toggle" href="#" role="button"
							data-bs-toggle="dropdown" aria-expanded="flase"
							id="dropdownMenuButton"> Categories </a>
							<ul class="dropdown-menu">
								<c:forEach items="${categories}" var="category">
									<input type="hidden" name="category_id"
										value="${category.category_id}" />
									<li><a class="dropdown-item" id="dropdown_item"
										href="${pageContext.request.contextPath}/ItemController?action=Category&category_id=${category.category_id}"
										data-category-id="${category.getCategory_id()}">
											${category.getCategory_name()} </a></li>

								</c:forEach>
								<li><a class="dropdown-item" id="dropdown_item"
									data-category-id="all"
									href="${pageContext.request.contextPath}/ItemController?action=list">
										All Items</a></li>
							</ul></li>


						<li class="nav-item">
							<form class="d-flex position-relative" role="search">
								<div class="input-group">
									<input class="form-control me-2" type="search"
										placeholder="Search Product" aria-label="Search"
										style="width: 300px;" id="search-item">
									<button class="btn btn-outline-success" type="button"
										id="search-button">Search</button>
									<div class="input-group-text" id="clear-button">
										<i class="bi bi-x-lg"></i>
										<!-- Bootstrap icon for 'x' -->
									</div>

								</div>
							</form>
						</li>

					</ul>
					<div class="ml-auto">
						<ul class="navbar-nav">
							<li class="nav-item"><a class="nav-link"
								id="addNewCategoryBtn" style="cursor: pointer;">Add Category</a>
							</li>
							<li class="nav-item"><a class="nav-link"
								href="admin_item_add.jsp">Add Item</a></li>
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
		<h4 style="font-size: 25px; font-weight: bold;">${MSG}</h4>
	</div>

	<div id="addCategoryFloatBox" class="float-card text-center"
		style="display: none;">
		<div class="card">
			<div class="card-body">
				<form action="${pageContext.request.contextPath}/ItemController"
					method="POST">
					<label for="categoryName">New Category Name:</label> <input
						type="text" id="categoryName" class="form-control"
						name="category_name"
						style="margin-top: 10px; margin-bottom: 10px;" required>
					<button id="addCategoryBtn" class="btn btn-primary mx-auto"
						style="display: block;">Add</button>
				</form>
			</div>
		</div>
	</div>

	<div class="text-center">
		<h4 style="font-size: 25px; font-weight: bold;">${CONDITIONSTATUS}</h4>
	</div>
	<!-- All item Container -->
	<div class="d-flex justify-content-center">
		<form action="ViewUncompletedOrderController" method="POST"
			class="form-inline">
			<button type="submit" class="btn btn-warning mx-4">Search
				Uncompleted Order</button>
		</form>
	</div>

	<div class="allItem_container" id="allItem_container">
		<div class="text-center align-items-center" id="no-results-message"
			style="display: none; height: 400px; font-size: 25px; font-weight: bold;">No
			Items Found!</div>

		<c:forEach items="${itemlist}" var="item">

			<div class="item_container" id="product-list"
				data-category="${item.category_id}">
				<img class="image_container"
					src="${pageContext.request.contextPath}/ItemImages/${item.getImage()}"
					alt="Photo" class="item_images">
				<div class="itemdata_container product">
					<span class="itemdata" id="item-name">
						${item.getItem_name()}</span> <br> <span class="itemdata"
						id="item-price"> ${dcf.format(item.getPrice())}</span><span>Ks</span>
					<br> <span class="itemdata">Quantity:
						${item.getStock_quantity()}</span> <br> <span class="itemdata">Exp-Date:
						${item.getExpired_date()} </span> <br>

				</div>
				<div class="btn_group d-flex justify-content-center mt-1">
					<button type="button" class="btn btn-warning mx-4"
						onclick="window.location.href = '${pageContext.request.contextPath}/ItemController?action=EDIT&item_id=${item.getItem_id()}'">Edit
						Item</button>
				</div>
			</div>
		</c:forEach>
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
</html>