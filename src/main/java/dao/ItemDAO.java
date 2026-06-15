package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.*;
import util.DBConnection;

public class ItemDAO {
	Connection connection = null;
	ResultSet resultSet = null;
	Statement statement = null;
	PreparedStatement preparedStatement = null;
	Item item = null;

	public ItemDAO(Connection connection) {
		super();
		this.connection = connection;
	}

	public ItemDAO() {

	}

	public List<Item> getAllItem() {
		List<Item> list = null;

		try {
			list = new ArrayList<Item>();
			String sql = "SELECT * FROM item";
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				item = new Item();
				item.setItem_id(resultSet.getInt("item_id"));
				item.setCategory_id(resultSet.getInt("category_id"));
				item.setItem_name(resultSet.getString("item_name"));
				item.setPrice(resultSet.getFloat("price"));
				item.setStock_quantity(resultSet.getInt("stock_quantity"));
				item.setExpired_date(resultSet.getString("expired_date"));
				item.setImage(resultSet.getString("image"));
				list.add(item);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public List<Item> getEachItemCategory(int category_id) {
		List<Item> list = null;

		try {
			list = new ArrayList<Item>();
			String sql = "SELECT * FROM item where category_id=" + category_id;
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				item = new Item();
				item.setItem_id(resultSet.getInt("item_id"));
				item.setCategory_id(resultSet.getInt("category_id"));
				item.setItem_name(resultSet.getString("item_name"));
				item.setPrice(resultSet.getFloat("price"));
				item.setStock_quantity(resultSet.getInt("stock_quantity"));
				item.setExpired_date(resultSet.getString("expired_date"));
				item.setImage(resultSet.getString("image"));
				list.add(item);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public Item getEditItem(int item_id) {
		Item item = null;
		try {
			item = new Item();
			String sql = "SELECT * FROM item where item_id=" + item_id;
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			if (resultSet.next()) {
				item.setItem_id(resultSet.getInt("item_id"));
				item.setCategory_id(resultSet.getInt("category_id"));
				item.setItem_name(resultSet.getString("item_name"));
				item.setPrice(resultSet.getFloat("price"));
				item.setStock_quantity(resultSet.getInt("stock_quantity"));
				item.setExpired_date(resultSet.getString("expired_date"));
				item.setImage(resultSet.getString("image"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return item;
	}

	public boolean update(Item item) {
		boolean flag = false;

		try {
			String sql = "UPDATE item SET category_id = ?, item_name = ?, price = ?, stock_quantity = ?, expired_date = ?, image = ? WHERE item_id = ?";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(sql);

			// Set parameters
			preparedStatement.setInt(1, item.getCategory_id());
			preparedStatement.setString(2, item.getItem_name());
			preparedStatement.setFloat(3, item.getPrice());
			preparedStatement.setInt(4, item.getStock_quantity());

			// Use COALESCE directly in the SQL query
			preparedStatement.setString(5, item.getExpired_date());

			preparedStatement.setString(6, item.getImage());
			preparedStatement.setInt(7, item.getItem_id());

			// Execute the update query
			int rowsUpdated = preparedStatement.executeUpdate();
			if (rowsUpdated > 0) {
				flag = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return flag;
	}

//	public Item addToCartItem(int item_id) {
//
//		Item item = null;
//		try {
//			item = new Item();
//			String sql = "SELECT * FROM item where item_id=" + item_id;
//			connection = DBConnection.openConnection();
//			statement = connection.createStatement();
//			resultSet = statement.executeQuery(sql);
//			if (resultSet.next()) {
//				item.setItem_id(resultSet.getInt("item_id"));
//				item.setCategory_id(resultSet.getInt("category_id"));
//				item.setItem_name(resultSet.getString("item_name"));
//				item.setPrice(resultSet.getFloat("price"));
//				item.setStock_quantity(resultSet.getInt("stock_quantity"));
//				item.setExpired_date(resultSet.getString("expired_date"));
//				item.setImage(resultSet.getString("image"));
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return item;
//	}

	public List<Cart> getCartProducts(ArrayList<Cart> cartList) {
		List<Cart> cart_item = new ArrayList<>();
		try {
			if (cartList.size() > 0) {
				for (Cart item : cartList) {
					String sql = "SELECT * FROM item where item_id=?";
					connection = DBConnection.openConnection();
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, item.getItem_id());
					resultSet = preparedStatement.executeQuery();
					while (resultSet.next()) {
						Cart row = new Cart();
						row.setImage(resultSet.getString("image"));
						row.setItem_id(resultSet.getInt("item_id"));
						row.setItem_name(resultSet.getString("item_name"));
						row.setPrice(resultSet.getFloat("price") * item.getQuantity());
						row.setQuantity(item.getQuantity());
						cart_item.add(row);
					}

				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		return cart_item;
	}

	public float getTotalCartPrice(ArrayList<Cart> cartList) {
		float sum = 0;
		try {
			if (cartList.size() > 0) {
				for (Cart item : cartList) {
					String sql = "SELECT * FROM item where item_id=?";
					connection = DBConnection.openConnection();
					preparedStatement = connection.prepareStatement(sql);
					preparedStatement.setInt(1, item.getItem_id());
					resultSet = preparedStatement.executeQuery();
					while (resultSet.next()) {
						sum += resultSet.getFloat("price") * item.getQuantity();
					}

				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		return sum;
	}

	public boolean checkStockQuantity(int cart_quantity, int item_id) {
		boolean flag = true;

		try {
			String sql = "SELECT * FROM item WHERE item_id=?";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1, item_id);
			resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				int stock_quantity = resultSet.getInt("stock_quantity");
				if (stock_quantity <= cart_quantity) {
					flag = false;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}

	public boolean updateWithoutExpDate(Item item) {
		boolean flag = false;

		try {
			String sql = "UPDATE item SET category_id = ?, item_name = ?, price = ?, stock_quantity = ?, image = ?, expired_date = NULL WHERE item_id = ?";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(sql);

			// Set parameters
			preparedStatement.setInt(1, item.getCategory_id());
			preparedStatement.setString(2, item.getItem_name());
			preparedStatement.setFloat(3, item.getPrice());
			preparedStatement.setInt(4, item.getStock_quantity());
			preparedStatement.setString(5, item.getImage());
			preparedStatement.setInt(6, item.getItem_id());

			// Execute the update query
			int rowsUpdated = preparedStatement.executeUpdate();
			if (rowsUpdated > 0) {
				flag = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return flag;
	}

	public boolean addNewItem(Item item) {
		boolean flag = false;

		try {
			String sql = "INSERT INTO item (category_id, item_name, price, stock_quantity, expired_date, image) VALUES (?, ?, ?, ?, ?, ?)";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(sql);

			// Set parameters
			preparedStatement.setInt(1, item.getCategory_id());
			preparedStatement.setString(2, item.getItem_name());
			preparedStatement.setFloat(3, item.getPrice());
			preparedStatement.setInt(4, item.getStock_quantity());
			preparedStatement.setString(5, item.getExpired_date());
			preparedStatement.setString(6, item.getImage());

			// Execute the insert query
			int rowsInserted = preparedStatement.executeUpdate();
			if (rowsInserted > 0) {
				flag = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}

	public boolean addNewItemWithoutExpDate(Item item) {
		boolean flag = false;

		try {
			String sql = "INSERT INTO item (category_id, item_name, price, stock_quantity, image) VALUES (?, ?, ?, ?, ?)";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(sql);

			// Set parameters
			preparedStatement.setInt(1, item.getCategory_id());
			preparedStatement.setString(2, item.getItem_name());
			preparedStatement.setFloat(3, item.getPrice());
			preparedStatement.setInt(4, item.getStock_quantity());
			preparedStatement.setString(5, item.getImage());

			// Execute the insert query
			int rowsInserted = preparedStatement.executeUpdate();
			if (rowsInserted > 0) {
				flag = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}

}
//	public List<Item> getEachItemInfo(int i) {
//		
//		List<Item> list = new ArrayList<>();
//		try {
//
//			String sql = "SELECT item_name,price,stock_quantity,expired_date FROM item WHERE item_id = ?" ;
//			connection = DBConnection.openConnection();
//			preparedStatement = connection.prepareStatement(sql);
//			preparedStatement.setInt(1, i);
//			resultSet = preparedStatement.executeQuery();
//			while (resultSet.next()) {
//				item = new Item();
//				item.setItem_name(resultSet.getString("item_name"));
//				item.setPrice(resultSet.getFloat("price"));
//				item.setStock_quantity(resultSet.getInt("stock_quantity"));
//				item.setExpired_date(resultSet.getString("expired_date"));
//				list.add(item);
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return list;
//
//	}

/*
 * public String getImageFileName() { String imagePath = "/ItemImages/";
 * String[] photoFiles = new
 * File(request.getServletContext().getRealPath(imagePath)).list(); if
 * (photoFiles != null) { for (String fileName : photoFiles) {
 * 
 * } } }
 */