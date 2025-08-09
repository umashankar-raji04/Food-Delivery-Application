package com.tap.dao;

import java.util.List;

import com.tap.models.Restaurant;

public interface restaurantDAO {


	public void addRestaurant(Restaurant  restaurant);
	
	public Restaurant getRestaurant(int restaurantId);
	
	public List<Restaurant> getAllRestaurant();
	
	public void updateRestaurant(Restaurant restaurant);
	
	public void deleteRestaurant(int restaurantId);
	
	
}
