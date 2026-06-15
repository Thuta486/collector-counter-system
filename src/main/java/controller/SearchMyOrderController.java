package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.*;
import model.Order;

@WebServlet("/SearchMyOrderController")
public class SearchMyOrderController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	OrderDAO orderDAO = null;
	ServiceDAO serviceDAO = null;

	RequestDispatcher dispatcher = null;

	public SearchMyOrderController() {
		orderDAO = new OrderDAO();
		serviceDAO = new ServiceDAO();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int customer_id = Integer.parseInt(request.getParameter("customer_id"));

		List<Order> order = orderDAO.getAllMyOrder(customer_id);

		request.setAttribute("order", order);

		dispatcher = request.getRequestDispatcher("/my_order.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
