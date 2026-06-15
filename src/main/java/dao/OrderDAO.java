package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Item;
import model.Order;
import util.DBConnection;

public class OrderDAO {
	Connection connection = null;
	ResultSet resultSet = null;
	Statement statement = null;
	PreparedStatement orderStatement = null;
	PreparedStatement orderItemStatement = null;
	PreparedStatement preparedStatement = null;

	Item item = null;

	public OrderDAO(Connection connection) {
		super();
		this.connection = connection;
	}

	public OrderDAO() {

	}

	public boolean insertOrder(Connection connection, Order order, boolean orderTableInserted) {
		boolean result = false;
		String order_status = "Pending";

		try {
			if (!orderTableInserted) {
				String orderSql = "INSERT INTO Orders (customer_id, service_id, order_date, order_status, total_price) VALUES (?, ?, ?, ?, ?)";
				orderStatement = connection.prepareStatement(orderSql);
				orderStatement.setInt(1, order.getCustomer_id());
				orderStatement.setInt(2, order.getService_id());
				orderStatement.setString(3, order.getOrder_date());
				orderStatement.setString(4, order_status);
				orderStatement.setFloat(5, order.getTotal_price());

				orderStatement.executeUpdate();
			}
			int lastOrderId = getLastOrderId(connection);

			String orderItemSql = "INSERT INTO order_item (order_id, item_id, quantity) VALUES (?, ?, ?)";
			orderItemStatement = connection.prepareStatement(orderItemSql);
			orderItemStatement.setInt(1, lastOrderId);
			orderItemStatement.setInt(2, order.getItem_id());
			orderItemStatement.setInt(3, order.getQunatity());

			orderItemStatement.executeUpdate();

			result = true;
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return result;
	}

	private int getLastOrderId(Connection connection) throws SQLException {
		int lastOrderId = 0;
		try (PreparedStatement statement = connection.prepareStatement("SELECT LAST_INSERT_ID()")) {
			try (ResultSet resultSet = statement.executeQuery()) {
				if (resultSet.next()) {
					lastOrderId = resultSet.getInt(1);
				}
			}
		}
		return lastOrderId;
	}

	public List<Order> getAllOrderPending() {
		List<Order> list = null;

		try {
			list = new ArrayList<Order>();
			String sql = "SELECT o.order_id, o.customer_id, o.service_id, o.order_date, o.total_price, "
					+ "c.name, s.pickup_time " + "FROM orders o "
					+ "INNER JOIN customer c ON o.customer_id = c.customer_id "
					+ "INNER JOIN service s ON o.service_id = s.service_id " + "WHERE o.order_status='Pending'";
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				Order order = new Order();
				order.setOrder_id(resultSet.getInt("order_id"));
				order.setCustomer_id(resultSet.getInt("customer_id"));
				order.setService_id(resultSet.getInt("service_id"));
				order.setOrder_date(resultSet.getString("order_date"));
				order.setTotal_price(resultSet.getFloat("total_price"));

				order.setCustomer_name(resultSet.getString("name"));
				order.setPickup_time(resultSet.getString("pickup_time"));

				list.add(order);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public List<Order> getOrderDetails(int order_id) {
		List<Order> list = null;
		try {
			list = new ArrayList<Order>();
			String sql = "SELECT oi.order_id, oi.item_id, oi.quantity, i.item_name, i.price, c.category_name "
					+ "FROM order_item oi " + "JOIN item i ON oi.item_id = i.item_id "
					+ "JOIN category c ON i.category_id = c.category_id " + "WHERE oi.order_id=" + order_id;
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				Order order = new Order();

				int orderId = resultSet.getInt("order_id");
				int itemId = resultSet.getInt("item_id");
				int quantity = resultSet.getInt("quantity");
				String itemName = resultSet.getString("item_name");
				float itemPrice = resultSet.getFloat("price");
				String categoryName = resultSet.getString("category_name");

				float totalPrice = quantity * itemPrice;

				order.setOrder_id(orderId);
				order.setItem_id(itemId);
				order.setItem_name(itemName);
				order.setCategory_name(categoryName);
				order.setPrice(itemPrice);
				order.setQunatity(quantity);
				order.setTotal_price(totalPrice);

				list.add(order);

			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public boolean updateOrderStatusAccept(int order_id, int collector_id) {
		boolean flag = false;
		String order_status = "Accepted";
		try {
			String sql = "UPDATE orders SET collector_id = ?, order_status = ? where order_id = ?";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1, collector_id);
			preparedStatement.setString(2, order_status);
			preparedStatement.setInt(3, order_id);

			int rowUpdated = preparedStatement.executeUpdate();
			if (rowUpdated > 0)
				flag = true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}

	public List<Order> getAllAcceptedOrder(int collector_id) {
		List<Order> list = null;

		try {
			list = new ArrayList<Order>();
			String sql = "SELECT o.order_id, o.customer_id, o.service_id, o.order_date, o.total_price, "
					+ "c.name, c.phone, s.pickup_time " + "FROM orders o "
					+ "INNER JOIN customer c ON o.customer_id = c.customer_id "
					+ "INNER JOIN service s ON o.service_id = s.service_id "
					+ "WHERE o.order_status='accepted' AND o.collector_id=" + collector_id;
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				Order order = new Order();
				order.setOrder_id(resultSet.getInt("order_id"));
				order.setCustomer_id(resultSet.getInt("customer_id"));
				order.setService_id(resultSet.getInt("service_id"));
				order.setOrder_date(resultSet.getString("order_date"));
				order.setTotal_price(resultSet.getFloat("total_price"));

				order.setCustomer_name(resultSet.getString("name"));
				order.setPhone(resultSet.getString("phone"));
				order.setPickup_time(resultSet.getString("pickup_time"));

				list.add(order);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public boolean updateStockQuantity(int order_id) {
		boolean flag = false;

		try {
			// Step 1: Retrieve item_id and quantity from order_item
			String getOrderItemQuery = "SELECT item_id, quantity FROM order_item WHERE order_id = ?";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(getOrderItemQuery);
			preparedStatement.setInt(1, order_id);
			resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				int item_id = resultSet.getInt("item_id");
				int quantity = resultSet.getInt("quantity");

				// Step 2: Update stock_quantity in the item table
				String updateStockQuantityQuery = "UPDATE item SET stock_quantity = stock_quantity - ? WHERE item_id = ?";
				preparedStatement = connection.prepareStatement(updateStockQuantityQuery);
				preparedStatement.setInt(1, quantity);
				preparedStatement.setInt(2, item_id);

				int rowUpdated = preparedStatement.executeUpdate();
				if (rowUpdated > 0) {
					flag = true;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return flag;
	}

	public boolean updateOrderStatusCollect(int order_id) {
		boolean flag = false;
		String order_status = "Collected";
		try {
			String sql = "UPDATE orders SET order_status = ? where order_id = ?";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, order_status);
			preparedStatement.setInt(2, order_id);

			int rowUpdated = preparedStatement.executeUpdate();
			if (rowUpdated > 0)
				flag = true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}

	public List<Order> getAllCollectedOrder(int collector_id) {
		List<Order> list = null;

		try {
			list = new ArrayList<Order>();
			String sql = "SELECT o.order_id, o.customer_id, o.service_id, o.order_date, o.total_price, "
					+ "c.name, c.phone, s.pickup_time " + "FROM orders o "
					+ "INNER JOIN customer c ON o.customer_id = c.customer_id "
					+ "INNER JOIN service s ON o.service_id = s.service_id "
					+ "WHERE o.order_status='collected' AND o.collector_id=" + collector_id;
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				Order order = new Order();
				order.setOrder_id(resultSet.getInt("order_id"));
				order.setCustomer_id(resultSet.getInt("customer_id"));
				order.setService_id(resultSet.getInt("service_id"));
				order.setOrder_date(resultSet.getString("order_date"));
				order.setTotal_price(resultSet.getFloat("total_price"));

				order.setCustomer_name(resultSet.getString("name"));
				order.setPhone(resultSet.getString("phone"));
				order.setPickup_time(resultSet.getString("pickup_time"));

				list.add(order);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public boolean updateOrderStatusComplete(int order_id) {
		boolean flag = false;
		String order_status = "Completed";
		try {
			String sql = "UPDATE orders SET order_status = ? where order_id = ?";
			connection = DBConnection.openConnection();
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, order_status);
			preparedStatement.setInt(2, order_id);

			int rowUpdated = preparedStatement.executeUpdate();
			if (rowUpdated > 0)
				flag = true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}

	public List<Order> getAllCompletedOrder(int collector_id) {
		List<Order> list = null;

		try {
			list = new ArrayList<Order>();
			String sql = "SELECT o.order_id, o.customer_id, o.service_id, o.order_date, o.total_price, "
					+ "c.name, c.phone, s.pickup_time " + "FROM orders o "
					+ "INNER JOIN customer c ON o.customer_id = c.customer_id "
					+ "INNER JOIN service s ON o.service_id = s.service_id "
					+ "WHERE o.order_status='completed' AND o.collector_id=" + collector_id;
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				Order order = new Order();
				order.setOrder_id(resultSet.getInt("order_id"));
				order.setCustomer_id(resultSet.getInt("customer_id"));
				order.setService_id(resultSet.getInt("service_id"));
				order.setOrder_date(resultSet.getString("order_date"));
				order.setTotal_price(resultSet.getFloat("total_price"));

				order.setCustomer_name(resultSet.getString("name"));
				order.setPhone(resultSet.getString("phone"));
				order.setPickup_time(resultSet.getString("pickup_time"));

				list.add(order);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;

	}

	public List<Order> getUncompletedOrder() {
		List<Order> list = null;

		try {
			list = new ArrayList<>();
			String sql = "SELECT o.order_id, o.customer_id, o.service_id, o.order_date, o.total_price, "
					+ "c.name AS customer_name, c.phone AS customer_phone, s.pickup_time, "
					+ "o.collector_id, cl.name AS collector_name, cl.phone AS collector_phone " + "FROM orders o "
					+ "INNER JOIN customer c ON o.customer_id = c.customer_id "
					+ "INNER JOIN service s ON o.service_id = s.service_id "
					+ "INNER JOIN collector cl ON o.collector_id = cl.collector_id "
					+ "WHERE o.order_status='collected'";
			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);
			while (resultSet.next()) {
				Order order = new Order();
				order.setOrder_id(resultSet.getInt("order_id"));
				order.setCustomer_id(resultSet.getInt("customer_id"));
				order.setService_id(resultSet.getInt("service_id"));
				order.setOrder_date(resultSet.getString("order_date"));
				order.setTotal_price(resultSet.getFloat("total_price"));

				order.setCustomer_name(resultSet.getString("customer_name"));
				order.setPhone(resultSet.getString("customer_phone"));
				order.setPickup_time(resultSet.getString("pickup_time"));

				order.setCollector_id(resultSet.getInt("collector_id"));
				order.setCollector_name(resultSet.getString("collector_name"));
				order.setCollector_phone(resultSet.getString("collector_phone"));

				list.add(order);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public boolean adminUpdateStockAndStatus(int order_id) {
		boolean flag = false;
		String order_status = "uncompleted";

		try {
			connection = DBConnection.openConnection();

			// Step 1: Retrieve item_id and quantity from order_item
			String getOrderItemQuery = "SELECT item_id, quantity FROM order_item WHERE order_id = ?";
			preparedStatement = connection.prepareStatement(getOrderItemQuery);
			preparedStatement.setInt(1, order_id);
			resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				int item_id = resultSet.getInt("item_id");
				int quantity = resultSet.getInt("quantity");

				// Step 2: Update stock_quantity in the item table
				String updateStockQuantityQuery = "UPDATE item SET stock_quantity = stock_quantity + ? WHERE item_id = ?";
				preparedStatement = connection.prepareStatement(updateStockQuantityQuery);
				preparedStatement.setInt(1, quantity);
				preparedStatement.setInt(2, item_id);

				int rowUpdated = preparedStatement.executeUpdate();

				if (rowUpdated > 0) {
					// Step 3: Update order_status in the order table
					String updateOrderStatusQuery = "UPDATE orders SET order_status = ? WHERE order_id = ?";
					preparedStatement = connection.prepareStatement(updateOrderStatusQuery);
					preparedStatement.setString(1, order_status);
					preparedStatement.setInt(2, order_id);

					int orderStatusUpdated = preparedStatement.executeUpdate();

					if (orderStatusUpdated > 0) {
						flag = true;
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return flag;
	}

	public List<Order> getAllMyOrder(int customer_id) {
		List<Order> list = null;

		try {
			list = new ArrayList<>();
			String sql = "SELECT o.order_id, o.order_date, o.total_price, s.pickup_time, s.charges_fees "
					+ "FROM orders o " + "JOIN service s ON o.service_id = s.service_id " + "WHERE o.customer_id = "
					+ customer_id;

			connection = DBConnection.openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(sql);

			while (resultSet.next()) {
				Order order = new Order();
				order.setOrder_id(resultSet.getInt("order_id"));
				order.setOrder_date(resultSet.getString("order_date"));
				order.setTotal_price(resultSet.getFloat("total_price"));
				order.setPickup_time(resultSet.getString("pickup_time"));
				order.setCharges_fees(resultSet.getFloat("charges_fees"));

				list.add(order);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

}
