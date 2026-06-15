package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.*;

@WebServlet("/CartItemRemoveController")
public class CartItemRemoveController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	RequestDispatcher dispatcher = null;
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		try (PrintWriter out = response.getWriter()) {
			String remove_item_id = request.getParameter("item_id");
			if (remove_item_id != null) {
				ArrayList<Cart> cart_list = (ArrayList<Cart>) request.getSession().getAttribute("cart-list");
				if (cart_list != null) {
					for (Cart c : cart_list) {
						if (c.getItem_id() == Integer.parseInt(remove_item_id)) {
							cart_list.remove(cart_list.indexOf(c));
							break;
						}
					}
				}
				dispatcher = request.getRequestDispatcher("/cart.jsp");
				dispatcher.forward(request, response);

			} else {
				dispatcher = request.getRequestDispatcher("/cart.jsp");
				dispatcher.forward(request, response);
			}

		}
	}

}
