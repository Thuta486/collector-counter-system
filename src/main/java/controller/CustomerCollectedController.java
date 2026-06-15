package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.OrderDAO;

@WebServlet("/CustomerCollectedController")
public class CustomerCollectedController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	OrderDAO orderDAO = null;
	RequestDispatcher dispatcher = null;

	public CustomerCollectedController() {
		orderDAO = new OrderDAO();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int order_id = Integer.parseInt(request.getParameter("order_id"));
		if (orderDAO.updateOrderStatusComplete(order_id)) {
			request.setAttribute("COMPLETE", "Order ID: " + order_id + " has been taken by Customer.");

			dispatcher = request.getRequestDispatcher("/order_collected.jsp");
			dispatcher.include(request, response);
		} else {
			request.setAttribute("COMPLETE", "fail to update order status");

			dispatcher = request.getRequestDispatcher("/order_collected.jsp");
			dispatcher.include(request, response);
		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
