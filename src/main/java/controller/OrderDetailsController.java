package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.OrderDAO;
import model.*;

@WebServlet("/OrderDetailsController")
public class OrderDetailsController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	OrderDAO orderDAO = null;
	RequestDispatcher dispatcher = null;

	public OrderDetailsController() {
		orderDAO = new OrderDAO();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int order_id = Integer.parseInt(request.getParameter("order_id"));
		List<Order> orderItem = orderDAO.getOrderDetails(order_id);

		request.setAttribute("orderitem", orderItem);
		request.setAttribute("VIEWDETAILS", "Item Details for Order ID " + order_id);
		request.setAttribute("order_id", order_id);

		dispatcher = request.getRequestDispatcher("/order_detail.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
