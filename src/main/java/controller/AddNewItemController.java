package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ItemDAO;
import model.Item;

@WebServlet("/AddNewItemController")
public class AddNewItemController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	RequestDispatcher dispatcher = null;
	ItemDAO itemDAO = null;

	public AddNewItemController() {
		itemDAO = new ItemDAO();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			int category_id = Integer.parseInt(request.getParameter("category_id"));
			String item_name = request.getParameter("item_name");
			float price = Float.parseFloat(request.getParameter("price"));
			int stock_quantity = Integer.parseInt(request.getParameter("stock_quantity"));
			String expired_date = request.getParameter("expired_date");
			String image = request.getParameter("fileNameHidden");

			Item item = new Item();

			item.setCategory_id(category_id);
			item.setItem_name(item_name);
			item.setPrice(price);
			item.setStock_quantity(stock_quantity);
			item.setImage(image);

			if (expired_date == null || expired_date.isEmpty()) {
				if (itemDAO.addNewItemWithoutExpDate(item)) {
					if (image == null || image.isEmpty()) {
						request.setAttribute("CONDITIONSTATUS", "Successfully added without Image!");
					} else {
						request.setAttribute("CONDITIONSTATUS", "Successfully added!");
					}
				} else {
					request.setAttribute("CONDITIONSTATUS", "Fail to Update! May be your Exp-Date Format is wrong!");
				}
			} else {
				item.setExpired_date(expired_date);
				if (itemDAO.addNewItem(item)) {
					if (image == null || image.isEmpty()) {
						request.setAttribute("CONDITIONSTATUS", "Successfully added without Image!");
					} else {
						request.setAttribute("CONDITIONSTATUS", "Successfully added!");
					}
				} else {
					request.setAttribute("CONDITIONSTATUS", "Fail to Update! May be your Exp-Date Format is wrong!");
				}
			}
			dispatcher = request.getRequestDispatcher("/admin.jsp");
			dispatcher.forward(request, response);
		} catch (

		NumberFormatException e) {

			e.printStackTrace(); // Log the exception for debugging

			request.setAttribute("CONDITIONSTATUS", "Invalid price or stock quantity.");
			dispatcher = request.getRequestDispatcher("/admin.jsp");
			dispatcher.forward(request, response);

		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
