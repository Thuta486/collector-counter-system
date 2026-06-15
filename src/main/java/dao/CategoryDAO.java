package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

import model.Category;
import util.DBConnection;

@WebServlet("/Category")
public class CategoryDAO extends HttpServlet {

	private static final long serialVersionUID = 1L;
	Connection connection = null;
	ResultSet resultSet = null;
	Statement statement = null;
	PreparedStatement preparedStatement = null;
	Category category = null;

	public List<Category> getAllCategories() {
		List<Category> list = null;

		try {
			list = new ArrayList<Category>();
			String sql = "SELECT * FROM category";
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				category = new Category();
				category.setCategory_id(resultSet.getInt("category_id"));
				category.setCategory_name(resultSet.getString("category_name"));

				list.add(category);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public boolean addNewCategory(Category category) {
		boolean flag = false;

		try {
			String sql = "INSERT INTO category(category_name) VALUES (?)";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, category.getCategory_name());
			int rowInserted = preparedStatement.executeUpdate();
			if (rowInserted > 0)
				flag = true;
		} catch (SQLException ex) {
			ex.printStackTrace();
		}
		return flag;
	}

	public boolean checkCategoryAlreadyExist(String category_name) {
		boolean flag = false;

		try {
			String sql = "SELECT * FROM category;";
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);

			while (resultSet.next()) {
				if (resultSet.getString("category_name").equalsIgnoreCase(category_name)) {
					flag = true;
					break;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}
}
