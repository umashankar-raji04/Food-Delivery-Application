package com.tap.daoimplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.menuDAO;
import com.tap.models.Menu;
import com.tap.utility.DBConnection;

public class MenuDAOImpl implements menuDAO {

	
	static final String addMenuQuery = "insert into menu (`menuid`,`restaurantid`,`itemname`,`description`,`price`,`isavailable`,`rating`,`imagepath`) values (?,?,?,?,?,?,?,?)";
	static final String getAllMenuQuesy = "select * from menu";
	static final String getMenuQuery ="select * from menu where menuid = ? ";
	static final String updateMenuQuery = "update menu set `itemname` = ? ,`description` =  ? ,`price` = ? ,`isavailable` = ? ,`rating` =  ? ,`imagepath` = ?  where menuid = ? ";
	static final String deleteMenuQuery = "delete from menu where menuid = ? ";
	static final String getAllMenuByRestaurantIdQuery ="select * from menu where restaurantid = ? ";
	
	@Override
	public int addMenu(Menu menu) {
		int res =0;
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement prepareStatement = connection.prepareStatement(addMenuQuery);
				){
			
			prepareStatement.setInt(1, menu.getMenuId());
			prepareStatement.setInt(2, menu.getRestaurantId());
			prepareStatement.setString(3, menu.getItemName());
			prepareStatement.setString(4, menu.getDescription());
			prepareStatement.setString(5, menu.getPrice());
			prepareStatement.setString(6, menu.getIsAvailable());
			prepareStatement.setString(7, menu.getRating());
			prepareStatement.setString(8, menu.getImagePath());
			
			
			System.out.println("added menu successfully");
			 res = prepareStatement.executeUpdate();
						
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}

	

	@Override
	public List<Menu> getAllMenu() {
		
		ArrayList<Menu> menuList = new ArrayList<Menu>();
		Menu menu = null;
		try(Connection connection = DBConnection.getConnection();
				Statement statement = connection.createStatement();)
			{
				
			ResultSet result = statement.executeQuery(getAllMenuQuesy);
			
			
			while(result.next()) {
				
				menu  = extractMenu(result);
				menuList.add(menu);
			}
			
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

		return menuList;
	}

	@Override
	public Menu getMenu(int menuId) {
		
		Menu menu  =null ; 
		
		
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement prepareStatement = connection.prepareStatement(getMenuQuery);
				){
			
			prepareStatement.setInt(1,menuId);
			
			ResultSet result = prepareStatement.executeQuery();
			
			if(result.next()) {
				menu = extractMenu(result);
				
			}
			else {
				System.out.println("no menu found in the menuid : "+menuId);
			}
			
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return menu;
	}
	
	Menu extractMenu(ResultSet result) throws SQLException {
		
		int menuid = result.getInt("menuid");
		int restaurantid = result.getInt("restaurantid");
		String itemname = result.getString("itemname");
		String description = result.getString("description");
		String price = result.getString("price");
		String isavailable = result.getString("isavailable");
		String rating = result.getString("rating");
		String imagepath= result.getString("imagepath");
	
	
		Menu menu = new Menu(menuid, restaurantid, itemname, description, price, isavailable, rating, imagepath);
		
		return menu;
		
	}
	
	@Override
	public void updateMenu(Menu menu) {

		try(Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(updateMenuQuery);
					){
		
			prepareStatement.setString(1, menu.getItemName());
			prepareStatement.setString(2, menu.getDescription());
			prepareStatement.setString(3, menu.getPrice());
			prepareStatement.setString(4, menu.getIsAvailable());
			prepareStatement.setString(5, menu.getRating());
			prepareStatement.setString(6, menu.getImagePath());
			prepareStatement.setInt(7, menu.getMenuId());
			
			int res = prepareStatement.executeUpdate();
			
			System.out.println("menu updated succesfully");
			
			
			
			
			
		}
		
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		
		
	}

	@Override
	public void deleteMenu(int menuId) {
		
		
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(deleteMenuQuery);
				){
			
			prepareStatement.setInt(1, menuId);
			
			int res = prepareStatement.executeUpdate();
			System.out.println("deleted the menu");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
	}



	@Override
	public List<Menu> getAllMenuByRestaurantId(int RestaurantId) {
		ArrayList<Menu> menuList = new ArrayList<Menu>();
		
		Menu menu = null;
		
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(getAllMenuByRestaurantIdQuery))
			{
				
			prepareStatement.setInt(1,RestaurantId);
			
			ResultSet result = prepareStatement.executeQuery();
			
			
			while(result.next()) {
				
				menu  = extractMenu(result);
				menuList.add(menu);
			}
			
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

		return menuList;
	}

}
