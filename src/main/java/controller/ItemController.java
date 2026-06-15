package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mysql.cj.Session;

import dao.CategoryDAO;
import dao.ItemDAO;
import model.Cart;
import model.Category;
import model.Item;

@WebServlet("/ItemController")
public class ItemController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	RequestDispatcher dispatcher = null;
	ItemDAO itemDAO = null;
	CategoryDAO categoryDAO = null;
	Session session;

	public ItemController() {
		itemDAO = new ItemDAO();
		categoryDAO = new CategoryDAO();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("action");
		if (action == null) {
			action = "list";
		}
		switch (action) {
		case "list":
			listAllItem(request, response);
			break;

		case "Category":
			getEachCategory(request, response);
			break;

//		case "adminHome":
//			adminPageGetAllItem(request, response);
//			break;

		case "EDIT":
			adminEdit(request, response);
			break;

//		case "customerHome":
//			customerPageGetAllItem(request, response);
//			break;

		case "logout":
			userLogout(request, response);
			break;

		default:
			listAllItem(request, response);
			break;
		}
	}

	void userLogout(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		HttpSession session = request.getSession();
		ArrayList<Cart> cart_list = (ArrayList<Cart>) request.getSession().getAttribute("cart-list");

		session.removeAttribute("auth");
		if (cart_list == null || cart_list.isEmpty()) {
			dispatcher = request.getRequestDispatcher("/all_item_list.jsp");
			dispatcher.forward(request, response);
		} else {
			cart_list.clear();
			dispatcher = request.getRequestDispatcher("/all_item_list.jsp");
			dispatcher.forward(request, response);
		}
	}

	void adminEdit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String item_id = request.getParameter("item_id");
		Item itemlist = itemDAO.getEditItem(Integer.parseInt(item_id));
		request.setAttribute("itemlist", itemlist);
		dispatcher = request.getRequestDispatcher("/admin_item_edit.jsp");
		dispatcher.forward(request, response);

	}

	void getEachCategory(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String category_id = request.getParameter("category_id");
		List<Item> itemlist = itemDAO.getEachItemCategory(Integer.parseInt(category_id));
		request.setAttribute("itemlist", itemlist);

		// this is the list for Category_name when the project run , <to show the
		// category_name in dropdown>
		List<Category> categories = categoryDAO.getAllCategories();
		request.setAttribute("categories", categories);

		dispatcher = request.getRequestDispatcher("/customer.jsp");
		dispatcher.forward(request, response);

	}

	void listAllItem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		List<Item> itemList = itemDAO.getAllItem();
		request.setAttribute("itemlist", itemList);

		// this is the list for Category_name when the project run , <to show the
		// category_name in dropdown>
		List<Category> categories = categoryDAO.getAllCategories();
		request.setAttribute("categories", categories);

		dispatcher = request.getRequestDispatcher("/all_item_list.jsp");
		dispatcher.forward(request, response);
	}

	void adminPageGetAllItem(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		List<Item> itemList = itemDAO.getAllItem();
		request.setAttribute("itemlist", itemList);

		// this is the list for Category_name when the project run , <to show the
		// category_name in dropdown>
		List<Category> categories = categoryDAO.getAllCategories();
		request.setAttribute("categories", categories);

		dispatcher = request.getRequestDispatcher("/admin.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String item_id = request.getParameter("item_id");

		if (item_id == null || item_id.isEmpty()) {
			String category_name = request.getParameter("category_name");
			Category category = new Category();
			category.setCategory_name(category_name);

			if (!categoryDAO.checkCategoryAlreadyExist(category_name)) {
				if (categoryDAO.addNewCategory(category)) {
					request.setAttribute("CONDITIONSTATUS", category_name + " is Successfully Added to Category List");
				} else {
					request.setAttribute("CONDITIONSTATUS", "Adding not Success");
				}
			} else {
				request.setAttribute("CONDITIONSTATUS", "Category Name: " + category_name + " is alraady exist!");
			}
			adminPageGetAllItem(request, response);
		} else {
			try {
				int category_id = Integer.parseInt(request.getParameter("category_id"));
				String item_name = request.getParameter("item_name");
				float price = Float.parseFloat(request.getParameter("price"));
				int stock_quantity = Integer.parseInt(request.getParameter("stock_quantity"));
				String expired_date = request.getParameter("expired_date");
				String fileName = request.getParameter("fileNameHidden");
				String original_image = request.getParameter("original_image");

				Item item = new Item();

				item.setItem_id(Integer.parseInt(item_id));
				item.setCategory_id(category_id);
				item.setItem_name(item_name);
				item.setPrice(price);
				item.setStock_quantity(stock_quantity);

				if (fileName == null || fileName.isEmpty()) {
					item.setImage(original_image);
				} else {
					item.setImage(fileName);
				}
				if (expired_date == null || expired_date.isEmpty()) {
					if (itemDAO.updateWithoutExpDate(item)) {
						request.setAttribute("CONDITIONSTATUS", "Successfully Updated!");
					} else {
						request.setAttribute("CONDITIONSTATUS",
								"Fail to Update! May be your Exp-Date Format is wrong!");

					}
				} else {
					item.setExpired_date(expired_date);
					if (itemDAO.update(item)) {
						request.setAttribute("CONDITIONSTATUS", "Successfully Updated!");
					} else {
						request.setAttribute("CONDITIONSTATUS",
								"Fail to Update! May be your Exp-Date Format is wrong!");

					}
				}

				adminPageGetAllItem(request, response);
			} catch (NumberFormatException e) {

				e.printStackTrace(); // Log the exception for debugging

				request.setAttribute("CONDITIONSTATUS", "Invalid price or stock quantity.");

				adminPageGetAllItem(request, response);

			}
		}
	}
}