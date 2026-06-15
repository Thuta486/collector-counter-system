package controller;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import dao.*;
import model.Customer;

@WebServlet("/CustomerController")
public class CustomerController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	CustomerDAO customerDAO = null;
	ItemDAO itemDAO = null;
	CategoryDAO categoryDAO = null;
	ItemController itemController = null;
	RequestDispatcher dispatcher = null;

	public CustomerController() {
		customerDAO = new CustomerDAO();
		itemController = new ItemController();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Customer customer = new Customer();
		customer.setName(request.getParameter("name"));
		customer.setPassword(request.getParameter("password"));
		customer.setEmail(request.getParameter("email"));
		customer.setPhone(request.getParameter("phone"));
		customer.setConfirmPassword(request.getParameter("confirmPassword"));
		String signUpStatus = customerDAO.checkSignUp(customer.getPassword(), customer.getEmail(), customer.getPhone(),
				customer.getConfirmPassword());

		if (signUpStatus.equals("both_exist")) {
			request.setAttribute("MSG", "Your data already exist! Please Login!");
			dispatcher = request.getRequestDispatcher("/login.jsp");
			dispatcher.forward(request, response);
		} else if (signUpStatus.equals("same_email")) {
			request.setAttribute("MSG", "We're sorry" + "  " + customer.getName() + " , Your Email already exist!");
			dispatcher = request.getRequestDispatcher("/sign_up.jsp");
			dispatcher.forward(request, response);
		} else if (signUpStatus.equals("invalid_phone_number")) {
			request.setAttribute("MSG",
					"We're sorry" + "  " + customer.getName() + " , Your PhoneNumber is not Valid!");
			dispatcher = request.getRequestDispatcher("/sign_up.jsp");
			dispatcher.forward(request, response);
		} else if (signUpStatus.equals("not_same_password")) {
			request.setAttribute("MSG",
					"We're sorry" + "  " + customer.getName() + " , Your ConfirmPassword is Wrong!");
			dispatcher = request.getRequestDispatcher("/sign_up.jsp");
			dispatcher.forward(request, response);
		} else if (signUpStatus.equals("sign_up_ok")) {
			if (customerDAO.addCustomerData(customer)) {
				request.setAttribute("MSG", "You have Successfully Signup. Please Login again.");
				dispatcher = request.getRequestDispatcher("/login.jsp");
				dispatcher.forward(request, response);
			}
		}
	}

}
