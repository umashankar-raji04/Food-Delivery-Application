package com.tap.daoimplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.restaurantDAO;
import com.tap.models.Restaurant;
import com.tap.models.User;
import com.tap.utility.DBConnection;

public class RestaurantDAOImpl implements restaurantDAO {

	static final String getAllRestaurantQuery = "select * from restaurant";
	static final String insertRestaurantQuery = "insert into `restaurant` (`restaurantid`,`name`,`address`,`phone`,`cuisinetype`,`deliverytime`,`adminuserid`,`rating`,`isactive`,`imagepath`) values (?,?,?,?,?,?,?,?,?,?)";
	static final String getRestaurantQuery = "select * from restaurant where `restaurantid` = ?";
	static final String updateRestaurantQuery = "UPDATE  restaurant set name = ?, address = ?, phone = ?, cuisinetype = ?, deliverytime = ? , rating = ? , isactive = ? , imagepath  = ?  WHERE restaurantid = ?";
	static final String deleteRestaurantQuery = "delete from restaurant where `restaurantId` = ?";
	
	@Override
	public List<Restaurant> getAllRestaurant() {
		
		ArrayList <Restaurant> list = new ArrayList <Restaurant>();
		
		
		Restaurant restaurant = null;
		
		
		try(Connection connection = DBConnection.getConnection();
			Statement statement = connection.createStatement();){
			
			ResultSet result = statement.executeQuery(getAllRestaurantQuery);
			
			while(result.next()) {
				
			restaurant = extractRestaurnat(result);
			
			list.add(restaurant);

			}
			
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	
	
	@Override
	public void addRestaurant(Restaurant restaurant) {
		
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement preparestatement = connection.prepareStatement(insertRestaurantQuery);){
		
			
		preparestatement.setInt(1,restaurant.getRestaurantId());
		preparestatement.setString(2,restaurant.getName());
		preparestatement.setString(3,restaurant.getAddress());
		preparestatement.setString(4,restaurant.getPhone());
		preparestatement.setString(5,restaurant.getCuisineType());
		preparestatement.setString(6,restaurant.getDeliveryTime());
		preparestatement.setInt(7,restaurant.getAdminUserId());
		preparestatement.setString(8,restaurant.getRating());
		preparestatement.setString(9,restaurant.getIsActive());
		preparestatement.setString(10,restaurant.getImagePath());
				
		int res = preparestatement.executeUpdate();
	
		}
		
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		
	}
	@Override
	public Restaurant getRestaurant(int restaurantId) {
		
		Restaurant restaurant = null;
		
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(getRestaurantQuery);){

			prepareStatement.setInt(1, restaurantId);
			
			ResultSet result = prepareStatement.executeQuery();
			
			
			 if(result.next()) {
				 restaurant = extractRestaurnat(result);
			 }
			 else {
				System.out.println("no restaurant found in the id " + restaurantId) ;
			 }
	
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return restaurant;
		
	}
	
	Restaurant extractRestaurnat(ResultSet result) throws SQLException{
		int restaurantid = result.getInt("restaurantid");
		String name= result.getString("name");
		String address= result.getString("address");
		String phone= result.getString("phone");
		String cuisinetype = result.getString("cuisinetype");
		String deliverytime = result.getString("deliverytime");
		int adminUserid = result.getInt("adminuserid");
		String rating = result.getString("rating");
		String isactive = result.getString("rating");
		String imagepath = result.getString("imagepath");
		
		Restaurant restaurant = new Restaurant(restaurantid, name, address, phone, cuisinetype, deliverytime, adminUserid, rating, isactive, imagepath);

		return restaurant;
	}
	
	
	
	@Override
	public void updateRestaurant(Restaurant restaurant) {
		
		
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement preparestatement = connection.prepareStatement(updateRestaurantQuery);){
			
			int restaurant_id = restaurant.getRestaurantId();
			
			
			preparestatement.setString(1,restaurant.getName());
			preparestatement.setString(2,restaurant.getAddress());
			preparestatement.setString(3,restaurant.getPhone());
			preparestatement.setString(4,restaurant.getCuisineType());
			preparestatement.setString(5,restaurant.getDeliveryTime());
			preparestatement.setString(6,restaurant.getRating());
			preparestatement.setString(7,restaurant.getIsActive());
			preparestatement.setString(8,restaurant.getImagePath());
			preparestatement.setInt(9,restaurant_id);
			
			int res = preparestatement.executeUpdate();
			
			System.out.println("restaurant updated successfully");
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
	}
	@Override
	public void deleteRestaurant(int restaurantId) {
		
		
		try(Connection connection = DBConnection.getConnection();
				Statement statement = connection.createStatement();){
			
			int res = statement.executeUpdate(deleteRestaurantQuery);
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}

	
	
	
	

}
