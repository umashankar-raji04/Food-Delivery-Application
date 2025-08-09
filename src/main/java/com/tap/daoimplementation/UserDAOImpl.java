package com.tap.daoimplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.models.User;
import com.tap.utility.DBConnection;

public class UserDAOImpl implements UserDAO {
	
	static final String getAllUserQuery = "select * from user";
	static final String insertUserQuery = "insert into `user` (`name`,`username`,`password`,`email`,`phone`,`address`,`role`,`createddate`,`lastlogindate`) values (?,?,?,?,?,?,?,?,?)";
	static final String getUserQuery = "select * from user where `userid` = ?";
	static final String updateUserQuery = "UPDATE user SET name = ?, password = ?, phone = ?, address = ?, role = ? WHERE userid = ?";
	static final String deleteUserQuery = "delete from user where `userid` = ?";
	static final String getUserByNameQuery = "select * from user where `username` = ? ";
	
	
	@Override
	public List<User> getAllUsers() {

		ArrayList<User> usersList= new ArrayList<User>();
		
		User user= null;
		
		
		try( Connection connection = DBConnection.getConnection();
				 
			Statement statement = connection.createStatement();
				){
			ResultSet result = statement.executeQuery(getAllUserQuery);
			
			while(result.next()) {
				
				user = extractUser(result);
				
				usersList.add(user);
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		System.out.println("all user fectched succesfully");

		 return usersList;
		 
	}

	
	@Override
	public int addUser(User user) {
		
		int res =0 ;
		
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(insertUserQuery)){
			
			prepareStatement.setString(1, user.getName());
			prepareStatement.setString(2, user.getUsername());
			prepareStatement.setString(3, user.getPassword());
			prepareStatement.setString(4, user.getEmail());
			prepareStatement.setString(5, user.getPhone());
			prepareStatement.setString(6, user.getAddress());
			prepareStatement.setString(7, user.getRole());
			prepareStatement.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			prepareStatement.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			
			
			res = prepareStatement.executeUpdate();
			if(res == 1) {
				System.out.println("user addded succesfully");
			}
			else {
				System.out.println("user not added");
			}	
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public User getUser(int userId) {
		User user=null;
		
		
		try(	Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(getUserQuery)) 
		{
			prepareStatement.setInt(1, userId);
	
			ResultSet result = prepareStatement.executeQuery();
			
			if (result.next()) {
	            user = extractUser(result); 
	        } else {
	            System.out.println("No user found with ID: " + userId);
	        }
			
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		System.out.println("fetched user succesfully");

		return user;
	
	}


	User extractUser(ResultSet result) throws SQLException{
		int userId = result.getInt("userid");
		String name = result.getString("name");
		String username = result.getString("username");
		String password = result.getString("password");
		String email = result.getString("email");
		String phone = result.getString("phone");
		String address = result.getString("address");
		String role = result.getString("role");
		
		User user = new User(userId, name, username, password, email, phone, address, role, null, null);
		
		return user;
	}
	
	@Override
	public void updateUser(User user) {
		
		try(Connection connection =  DBConnection.getConnection();
			PreparedStatement prepareStatement = connection.prepareStatement(updateUserQuery);	
			){	
			
		prepareStatement.setString(1,user.getName());
		prepareStatement.setString(2,user.getPassword());
		prepareStatement.setString(3,user.getPhone());
		prepareStatement.setString(4,user.getAddress());
		prepareStatement.setString(5,user.getRole());
		prepareStatement.setInt(6,user.getUserid());
		
		int res = prepareStatement.executeUpdate();
		System.out.println("user updated succesfully");

		
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	
	}

	@Override
	public void deleteUser(int userId) {
		

		try(Connection connection =  DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(deleteUserQuery);	
				){
		
			prepareStatement.setInt(1, userId);
			
			int res = prepareStatement.executeUpdate();
			System.out.println("user deleted succesfully");

			
		}
		
		catch(SQLException e) {
		e.printStackTrace();
		}
	}


	@Override
	public User getUserByName(String username) {
		
		User user = new User(username, username, username, username, username);
		
		
		try(	Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(getUserByNameQuery)) 
		{
			prepareStatement.setString(1, username);
	
			ResultSet result = prepareStatement.executeQuery();
			
			if (result.next()) {
	            user = extractUser(result); 
	        } else {
	            System.out.println("No user found with ID: " + username);
	        }
			
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		System.out.println("fetched user succesfully");

		return user;
	}
	
}
