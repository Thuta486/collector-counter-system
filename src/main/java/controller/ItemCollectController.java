package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.OrderDAO;

@WebServlet("/ItemCollectController")
public class ItemCollectController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	OrderDAO orderDAO = null;
	RequestDispatcher dispatcher = null;

	public ItemCollectController() {
		orderDAO = new OrderDAO();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int order_id = Integer.parseInt(request.getParameter("order_id"));
		if (orderDAO.updateStockQuantity(order_id) && orderDAO.updateOrderStatusCollect(order_id)) {
			request.setAttribute("COLLECT", "Order ID: " + order_id + " has been collected. Items' Stock Quantity Changed.");

			dispatcher = request.getRequestDispatcher("/order_accepted.jsp");
			dispatcher.include(request, response);
		} else {
			request.setAttribute("COLLECT", "fail to update");

			dispatcher = request.getRequestDispatcher("/order_accepted.jsp");
			dispatcher.include(request, response);
		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
