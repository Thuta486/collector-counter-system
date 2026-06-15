package dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

import model.People;
import util.DBConnection;

@WebServlet("/LoginDAO")
public class LoginDAO extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	ResultSet resultSet = null;
	Statement statement = null;
	PreparedStatement preparedStatement = null;

	// bl thu a nay nae login win ll tite sit tl, p yin ae role nae win tae a kar
	// password nae email nae tu lr sit tl , true or false retrun pyan ml

	public People checkLogin(String role, String password, String email) {
		People people = null;
		String sql = null;
		try {
			if (role.equals("admin")) {
				sql = "SELECT * FROM admin";
				connection = DBConnection.openConnection();
				statement = connection.createStatement();
				resultSet = statement.executeQuery(sql);
				while (resultSet.next()) {
					if (resultSet.getString("password").equals(password)
							&& resultSet.getString("email").equals(email)) {
						people = new People();
						people.setPeople_id(resultSet.getInt("admin_id"));
						people.setName(resultSet.getString("name"));
						people.setEmail(resultSet.getString("email"));
						people.setPassword(resultSet.getString("password"));
						people.setPhone(resultSet.getString("phone"));
						break;
					}
				}

			} else if (role.equals("customer")) {
				sql = "SELECT * FROM customer";
				connection = DBConnection.openConnection();
				statement = connection.createStatement();
				resultSet = statement.executeQuery(sql);
				while (resultSet.next()) {
					if (resultSet.getString("password").equals(password)
							&& resultSet.getString("email").equals(email)) {
						people = new People();
						people.setPeople_id(resultSet.getInt("customer_id"));
						people.setName(resultSet.getString("name"));
						people.setEmail(resultSet.getString("email"));
						people.setPassword(resultSet.getString("password"));
						people.setPhone(resultSet.getString("phone"));
						break;
					}
				}

			} else if (role.equals("collector")) {
				sql = "SELECT * FROM collector";
				connection = DBConnection.openConnection();
				statement = connection.createStatement();
				resultSet = statement.executeQuery(sql);
				while (resultSet.next()) {
					if (resultSet.getString("password").equals(password)
							&& resultSet.getString("email").equals(email)) {
						people = new People();
						people.setPeople_id(resultSet.getInt("collector_id"));
						people.setName(resultSet.getString("name"));
						people.setEmail(resultSet.getString("email"));
						people.setPassword(resultSet.getString("password"));
						people.setPhone(resultSet.getString("phone"));
						break;
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return people;
	}

	// Check the role, and then check again password and email to get the name of
	// that role
	// because we want to present that welcome back + "name" in Login Controller.(at
	// line 42)
	public String retrieveLoginName(String role, String password, String email) {
		String name = null;
		String sql = null;
		try {
			if (role.equals("admin")) {
				sql = "SELECT name FROM admin WHERE password = ? AND email = ?";
			} else if (role.equals("customer")) {
				sql = "SELECT name FROM customer WHERE password = ? AND email = ?";
			} else if (role.equals("collector")) {
				sql = "SELECT name FROM collector WHERE password = ? AND email = ?";
			}
			connection = DBConnection.openConnection();
			PreparedStatement statement = connection.prepareStatement(sql);
			statement.setString(1, password);
			statement.setString(2, email);
			resultSet = statement.executeQuery();
			if (resultSet.next()) {
				name = resultSet.getString("name");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return name;
	}

	// check whether email is wrong or password is wrong.
	public String checkEmailAndPassword(String role, String password, String email) {
		String output = null;
		String sql = null;
		try {
			if (role.equals("admin")) {
				sql = "SELECT * FROM admin";
			} else if (role.equals("collector")) {
				sql = "SELECT * FROM collector";
			} else if (role.equals("customer")) {
				sql = "SELECT * FROM customer";
			}

			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				if (resultSet.getString("password").equals(password)) {
					output = "email";
					break;
				} else if (resultSet.getString("email").equals(email)) {
					output = "password";
					break;
				} else {
					output = "bothfasle";
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return output;
	}

}
