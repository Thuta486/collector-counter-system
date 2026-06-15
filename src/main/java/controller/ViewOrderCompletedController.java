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

@WebServlet("/ViewOrderCompletedController")
public class ViewOrderCompletedController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	OrderDAO orderDAO = null;
	RequestDispatcher dispatcher = null;

	public ViewOrderCompletedController() {
		orderDAO = new OrderDAO();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int collector_id = Integer.parseInt(request.getParameter("collector_id"));

		List<Order> completedOrder = orderDAO.getAllCompletedOrder(collector_id);

		request.setAttribute("completedOrder", completedOrder);

		dispatcher = request.getRequestDispatcher("/order_completed.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
