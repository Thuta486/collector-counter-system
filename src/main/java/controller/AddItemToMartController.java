package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.*;
import dao.*;

@WebServlet("/AddItemToMartController")
public class AddItemToMartController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	OrderDAO orderDAO = null;
	RequestDispatcher dispatcher = null;

	public AddItemToMartController() {
		orderDAO = new OrderDAO();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int order_id = Integer.parseInt(request.getParameter("order_id"));

		if (orderDAO.adminUpdateStockAndStatus(order_id)) {

			request.setAttribute("MSG",
					"Items from Order ID: " + order_id + " has been updated. Items' Stock Quantity Changed.");

			dispatcher = request.getRequestDispatcher("/admin_uncompleted_order.jsp");
			dispatcher.include(request, response);
		} else {
			request.setAttribute("MSG", "fail to update");

			dispatcher = request.getRequestDispatcher("/admin_uncompleted_order.jsp");
			dispatcher.include(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
