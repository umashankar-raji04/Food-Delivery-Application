package com.tap.dao;

import java.util.List;

import com.tap.models.Menu;

public interface menuDAO {
	
	
	public int addMenu(Menu menu);
	
	public Menu getMenu(int menuId);

	public List<Menu> getAllMenuByRestaurantId(int RestaurantId);
	
	public List<Menu> getAllMenu();
	
	public void updateMenu(Menu menu);
	
	public void deleteMenu(int menuId);
	
	
	
}
