package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.OrderDAO;

@WebServlet("/OrderAcceptController")
public class OrderAcceptController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	OrderDAO orderDAO = null;
	RequestDispatcher dispatcher = null;

	public OrderAcceptController() {
		orderDAO = new OrderDAO();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int order_id = Integer.parseInt(request.getParameter("order_id"));
		int collector_id = Integer.parseInt(request.getParameter("collector_id"));

		if (orderDAO.updateOrderStatusAccept(order_id, collector_id)) {
			request.setAttribute("ACCEPT", "Successfully Accepted Order ID " + order_id);
			request.setAttribute("order_id", order_id);

			dispatcher = request.getRequestDispatcher("/OrderSearchController");
			dispatcher.include(request, response);
		} else {
			request.setAttribute("ACCEPT", "Fail to Accept Order ID " + order_id);
			request.setAttribute("order_id", order_id);

			dispatcher = request.getRequestDispatcher("/OrderSearchController");
			dispatcher.include(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		doGet(request, response);
	}

}
