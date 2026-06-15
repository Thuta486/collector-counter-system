package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.*;
import model.*;
import util.DBConnection;

@WebServlet("/CheckOutController")
public class CheckOutController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	RequestDispatcher dispatcher = null;
	ItemDAO itemDAO = null;
	CategoryDAO categoryDAO = null;

	public CheckOutController() {
		itemDAO = new ItemDAO();
		categoryDAO = new CategoryDAO();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");

		try (PrintWriter out = response.getWriter()) {
			String service_id = request.getParameter("pickupTime");

			float total_price = Float.parseFloat(request.getParameter("total"));

			Date currentDate = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			String formattedDate = sdf.format(currentDate);

			// SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			// Date date = new Date();
			ArrayList<Cart> cart_list = (ArrayList<Cart>) request.getSession().getAttribute("cart-list");

			People user = (People) request.getSession().getAttribute("customer_user");
			People auth = (People) request.getSession().getAttribute("customer" + user.getPeople_id());

			boolean orderTableInserted = false;

			// Assuming you have a valid Connection object named 'connection' here
			try (Connection connection = DBConnection.openConnection()) {
				if (cart_list.size() == 0) {
					request.setAttribute("CARTINFO",
							"Your Cart is empty! please add some items! <a href='" + request.getContextPath()
									+ "/ItemController?action=customerHome" + "'>Go to Home Page</a>");

					dispatcher = request.getRequestDispatcher("cart.jsp");
					dispatcher.forward(request, response);

				} else {
					for (Cart c : cart_list) {
						Order order = new Order();
						order.setCustomer_id(auth.getPeople_id());
						order.setService_id(Integer.parseInt(service_id));
						order.setOrder_date(formattedDate);
						order.setTotal_price(total_price);
						order.setItem_id(c.getItem_id());
						order.setQunatity(c.getQuantity());

						OrderDAO orderDAO = new OrderDAO();
						boolean result = orderDAO.insertOrder(connection, order, orderTableInserted);
						orderTableInserted = true;
						if (!result)
							break;
					}
					cart_list.clear();

					List<Item> itemList = itemDAO.getAllItem();
					request.setAttribute("itemlist", itemList);

					// this is the list for Category_name when the project run , <to show the
					// category_name in dropdown>
					List<Category> categories = categoryDAO.getAllCategories();
					request.setAttribute("categories", categories);

					request.setAttribute("ORDERSUCCESS",
							"Your Order is pending. We will let you know when it is ready to collect.");
					dispatcher = request.getRequestDispatcher("customer.jsp");
					dispatcher.forward(request, response);
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
