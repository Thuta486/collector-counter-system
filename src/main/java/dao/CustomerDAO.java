package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import model.Customer;
import util.DBConnection;

@WebServlet("/CustomerDAO")
public class CustomerDAO extends HttpServlet {
	private static final long serialVersionUID = 1L;

	Connection connection = null;
	ResultSet resultSet = null;
	Statement statement = null;
	PreparedStatement preparedStatement = null;

	public boolean addCustomerData(Customer customer) {
		boolean flag = false;
		try {
			String sql = "INSERT INTO customer(name, password, email, phone) VALUES (?,?,?,?)";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, customer.getName());
			preparedStatement.setString(2, customer.getPassword());
			preparedStatement.setString(3, customer.getEmail());
			preparedStatement.setString(4, customer.getPhone());
			int rowInserted = preparedStatement.executeUpdate();
			if (rowInserted > 0)
				flag = true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}

	public String checkSignUp(String password, String email, String phone, String confirmPassword) {
		String condition = null;
		String phoneNumber = phone;
		try {
			String sql = "SELECT * FROM customer";
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				if (resultSet.getString("password").equals(password) && resultSet.getString("email").equals(email)) {
					condition = "both_exist";
					break;
				} else if (resultSet.getString("email").equals(email)) {
					condition = "same_email";
					break;
				} else if (!(isValidPhoneNumber(phoneNumber))) {
					condition = "invalid_phone_number";
					break;
				} else if (!(password.equals(confirmPassword))) {
					condition = "not_same_password";
					break;
				} else {
					condition = "sign_up_ok";
				}

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return condition;
	}

	public static boolean isValidPhoneNumber(String phoneNumber) {
		// Regular expression to match only digits (0-9)
		String regex = "\\d{11}";

		// Check if the phoneNumber matches the regex pattern
		return phoneNumber.matches(regex);
	}
}
