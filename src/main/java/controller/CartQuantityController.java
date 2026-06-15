package controller;

import java.io.IOException;

import java.io.PrintWriter;
import java.util.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.*;
import model.*;

@WebServlet("/CartQuantityController")
public class CartQuantityController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	RequestDispatcher dispatcher = null;
	ItemDAO itemDAO = null;
	CategoryDAO categoryDAO = null;

	public CartQuantityController() {
		itemDAO = new ItemDAO();
		categoryDAO = new CategoryDAO();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html;charset=UTF-8");

		try (PrintWriter out = response.getWriter()) {
			String action = request.getParameter("action");
			int item_id = Integer.parseInt(request.getParameter("item_id"));
			ArrayList<Cart> cart_list = (ArrayList<Cart>) request.getSession().getAttribute("cart-list");

			if (action != null && item_id >= 1) {
				if (action.equals("inc")) {
					for (Cart c : cart_list) {
						if (c.getItem_id() == item_id) {
							int quantity = c.getQuantity();
							if (itemDAO.checkStockQuantity(quantity, item_id)) {
								quantity++;
								c.setQuantity(quantity);
								dispatcher = request.getRequestDispatcher("/cart.jsp");
								dispatcher.forward(request, response);
							} else {
								String cartMessage = "You cant't add more quantity! Out of stock!";
								request.setAttribute("CARTINFO", cartMessage);
								dispatcher = request.getRequestDispatcher("/cart.jsp");
								dispatcher.forward(request, response);
							}
						}
					}
				}

				if (action.equals("dec")) {
					for (Cart c : cart_list) {
						if (c.getItem_id() == item_id && c.getQuantity() > 1) {
							int quantity = c.getQuantity();
							quantity--;
							c.setQuantity(quantity);
							break;
						}
					}
					dispatcher = request.getRequestDispatcher("/cart.jsp");
					dispatcher.forward(request, response);
				}
			} else {
				dispatcher = request.getRequestDispatcher("/cart.jsp");
				dispatcher.forward(request, response);
			}
		}
	}

}
