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

@WebServlet("/OrderSearchController")
public class OrderSearchController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	OrderDAO orderDAO = null;
	RequestDispatcher dispatcher = null;
       public OrderSearchController() {
    	   orderDAO = new OrderDAO();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Order> orderList = orderDAO.getAllOrderPending();
		request.setAttribute("orderlist", orderList);
		
		dispatcher = request.getRequestDispatcher("/order_search.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
