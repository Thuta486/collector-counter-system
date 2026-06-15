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

@WebServlet("/ViewOrderCollectedController")
public class ViewOrderCollectedController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	OrderDAO orderDAO = null;
	RequestDispatcher dispatcher = null;

	public ViewOrderCollectedController() {
		orderDAO = new OrderDAO();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int collector_id = Integer.parseInt(request.getParameter("collector_id"));

		List<Order> collectedOrder = orderDAO.getAllCollectedOrder(collector_id);

		request.setAttribute("collectedOrder", collectedOrder);

		dispatcher = request.getRequestDispatcher("/order_collected.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
