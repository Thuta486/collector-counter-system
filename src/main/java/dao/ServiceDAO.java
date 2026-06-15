package dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import util.DBConnection;

public class ServiceDAO {
	Connection connection = null;
	ResultSet resultSet = null;
	Statement statement = null;
	PreparedStatement preparedStatement = null;

	public float getServiceCharges(int service_id) throws SQLException {
		float serviceCharges = 0; // Use camelCase for variable names
		String sql = "SELECT * FROM service where service_id=?";

		connection = DBConnection.openConnection();
		preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setInt(1, service_id);
		resultSet = preparedStatement.executeQuery();
		if (resultSet.next())
			serviceCharges = resultSet.getFloat("charges_fees");

		return serviceCharges;
	}

	public String getPickupTime(int service_id) throws SQLException {
		String pickupTime = null;
		String sql = "SELECT * FROM service where service_id=?";
		connection = DBConnection.openConnection();
		preparedStatement = connection.prepareStatement(sql);
		preparedStatement.setInt(1, service_id);
		resultSet = preparedStatement.executeQuery();
		if (resultSet.next())
			pickupTime = resultSet.getString("pickup_time");

		return pickupTime;
	}
}
