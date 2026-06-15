package controller;

import java.io.IOException;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.CategoryDAO;
import dao.ItemDAO;
import dao.OrderDAO;
import dao.ServiceDAO;
import model.*;
import util.DBConnection;

@WebServlet("/CartController")
public class CartController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	RequestDispatcher dispatcher = null;
	ItemDAO itemDAO = null;
	CategoryDAO categoryDAO = null;
	ServiceDAO serviceDAO = null;

	public CartController() {
		itemDAO = new ItemDAO();
		categoryDAO = new CategoryDAO();
		serviceDAO = new ServiceDAO();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");

		try (PrintWriter out = response.getWriter()) {
			ArrayList<Cart> cartList = new ArrayList<>();
			int item_id = Integer.parseInt(request.getParameter("item_id"));
			String item_name = request.getParameter("item_name");
			int stock_quantity = Integer.parseInt(request.getParameter("stock_quantity"));
			// int people_id = Integer.parseInt(request.getParameter("people_id"));

			if (stock_quantity == 0) {
				request.setAttribute("STOCKSTATUS", "Sorry. " + item_name + " is out of stock right now.");

				List<Item> itemList = itemDAO.getAllItem();
				request.setAttribute("itemlist", itemList);

				// this is the list for Category_name when the project run , <to show the
				// category_name in dropdown>
				List<Category> categories = categoryDAO.getAllCategories();
				request.setAttribute("categories", categories);

				dispatcher = request.getRequestDispatcher("/customer.jsp");
				dispatcher.forward(request, response);
			} else {

				Cart cart = new Cart();
				cart.setItem_id(item_id);
				cart.setQuantity(1);
				cart.setItem_name(item_name);
				HttpSession session = request.getSession();
				ArrayList<Cart> cart_list = (ArrayList<Cart>) session.getAttribute("cart-list");
				if (cart_list == null) {

					cartList.add(cart);
					session.setAttribute("cart-list", cartList);

					List<Item> itemList = itemDAO.getAllItem();
					request.setAttribute("itemlist", itemList);

					// this is the list for Category_name when the project run , <to show the
					// category_name in dropdown>
					List<Category> categories = categoryDAO.getAllCategories();
					request.setAttribute("categories", categories);

					dispatcher = request.getRequestDispatcher("/customer.jsp");
					dispatcher.forward(request, response);
				} else {
					cartList = cart_list;

					boolean exist = false;
					for (Cart c : cart_list) {
						if (c.getItem_id() == item_id) {
							exist = true;

							String cartMessage = c.getItem_name()
									+ " is already in cart! <a href='cart.jsp'>Go to Cart Page</a>";
							request.setAttribute("CARTINFO", cartMessage);
							List<Item> itemList = itemDAO.getAllItem();
							request.setAttribute("itemlist", itemList);

							// this is the list for Category_name when the project run , <to show the
							// category_name in dropdown>
							List<Category> categories = categoryDAO.getAllCategories();
							request.setAttribute("categories", categories);
							dispatcher = request.getRequestDispatcher("/customer.jsp");
							dispatcher.forward(request, response);
						}
					}
					if (!exist) {
						cartList.add(cart);
						List<Item> itemList = itemDAO.getAllItem();
						request.setAttribute("itemlist", itemList);

						// this is the list for Category_name when the project run , <to show the
						// category_name in dropdown>
						List<Category> categories = categoryDAO.getAllCategories();
						request.setAttribute("categories", categories);
						dispatcher = request.getRequestDispatcher("/customer.jsp");
						dispatcher.forward(request, response);
					}
				}
			}
		}

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");

		try (PrintWriter out = response.getWriter()) {
			int service_id = Integer.parseInt(request.getParameter("pickupTime"));
			float total_price = Float.parseFloat(request.getParameter("total"));
			float service_charges = serviceDAO.getServiceCharges(service_id);
			String pickup_time = serviceDAO.getPickupTime(service_id);

			request.setAttribute("pickup_time", pickup_time);
			request.setAttribute("service_id", service_id);
			request.setAttribute("service_charges", service_charges);
			request.setAttribute("total_price", total_price);

			dispatcher = request.getRequestDispatcher("/checkout.jsp");
			dispatcher.forward(request, response);
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}