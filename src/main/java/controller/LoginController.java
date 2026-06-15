package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.CategoryDAO;
import dao.ItemDAO;
import dao.LoginDAO;
import model.Category;
import model.Item;
import model.People;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	LoginDAO loginDAO = null;
	RequestDispatcher dispatcher = null;
	People people = new People();
	ItemController itemController = null;
	ItemDAO itemDAO = null;
	CategoryDAO categoryDAO = null;

	public LoginController() {
		loginDAO = new LoginDAO();
		itemDAO = new ItemDAO();
		categoryDAO = new CategoryDAO();

		itemController = new ItemController();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setAttribute("NOTLOGIN",
				"You can't add items to Cart. You need to login first. <a href='login.jsp'>Go to Login Page</a>");
		dispatcher = request.getRequestDispatcher("all_item_list.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		people.setPassword(request.getParameter("password"));
		people.setEmail(request.getParameter("email"));

		People user = loginDAO.checkLogin(request.getParameter("role"), people.getPassword(), people.getEmail());

		if (user != null) {

			// request.getSession().setAttribute("auth", user);
			// System.out.print("user logged in");

			String loginName = loginDAO.retrieveLoginName(request.getParameter("role"), people.getPassword(),
					people.getEmail());
			request.setAttribute("MSG", "Welcome " + "  " + loginName);

			switch (request.getParameter("role")) {

			case "admin":
				//System.out.println("user_id"+ user.getPeople_id());
		        request.getSession().setAttribute("admin" + user.getPeople_id(), user);
		        request.getSession().setAttribute("admin_user", user);
		        //request.getSession().setAttribute("role", "admin");
				List<Item> itemList = itemDAO.getAllItem();
				request.setAttribute("itemlist", itemList);

				// this is the list for Category_name when the project run , <to show the
				// category_name in dropdown>
				List<Category> categories = categoryDAO.getAllCategories();
				request.setAttribute("categories", categories);
				dispatcher = request.getRequestDispatcher("/admin.jsp");
				dispatcher.forward(request, response);

				break;

			case "customer":
				request.getSession().setAttribute("customer" + user.getPeople_id(), user);
		        request.getSession().setAttribute("customer_user", user);
		        //request.getSession().setAttribute("role", "customer");

		        
				itemList = itemDAO.getAllItem();
				request.setAttribute("itemlist", itemList);

				// this is the list for Category_name when the project run , <to show the
				// category_name in dropdown>
				categories = categoryDAO.getAllCategories();
				request.setAttribute("categories", categories);
				dispatcher = request.getRequestDispatcher("/customer.jsp");
				dispatcher.forward(request, response);

				break;

			case "collector":
				request.getSession().setAttribute("collector" + user.getPeople_id(), user);
		        request.getSession().setAttribute("collector_user", user);
		        //request.getSession().setAttribute("role", "collector");
				dispatcher = request.getRequestDispatcher("/collector.jsp");
				dispatcher.forward(request, response);
				break;

			default:
				break;
			}

		} else {
			switch (request.getParameter("role")) {

			case "admin":
				falseCheckOfEmailOrPassword(request, response);
				break;

			case "customer":
				falseCheckOfEmailOrPassword(request, response);
				break;

			case "collector":
				falseCheckOfEmailOrPassword(request, response);
				break;

			default:
				break;
			}
		}
	}

	protected void falseCheckOfEmailOrPassword(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		if (loginDAO.checkEmailAndPassword(request.getParameter("role"), people.getPassword(), people.getEmail())
				.equals("email")) {
			request.setAttribute("MSG", "Your email is wrong, Please login again!");
			dispatcher = request.getRequestDispatcher("/login.jsp");
			dispatcher.forward(request, response);
		} else if (loginDAO.checkEmailAndPassword(request.getParameter("role"), people.getPassword(), people.getEmail())
				.equals("password")) {
			request.setAttribute("MSG", "Your password is wrong, Please login again!");
			dispatcher = request.getRequestDispatcher("/login.jsp");
			dispatcher.forward(request, response);
		} else {
			request.setAttribute("MSG", "Both your email and password are wrong, Please login again!");
			dispatcher = request.getRequestDispatcher("/login.jsp");
			dispatcher.forward(request, response);
		}
	}
}
