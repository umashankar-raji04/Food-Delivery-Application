package com.tap.models;

public class Menu {

	private int menuId;
	private int restaurantId;
	private String itemName;
	private String Description;
	private String Price;
	private String isAvailable;
	private String rating;
	private String imagePath;
	
	public Menu() {
		super();
	}

	
	public Menu(int menuId ,String itemName, String description, String price, String isAvailable, String rating,
			String imagePath) {
		super();
		this.menuId = menuId;
		this.itemName = itemName;
		this.Description = description;
		this.Price = price;
		this.isAvailable = isAvailable;
		this.rating = rating;
		this.imagePath = imagePath;
		
		}


	public Menu(int menuId, int restaurantId, String itemName, String description, String price, String isAvailable,
			String rating, String imagePath) {
		super();
		this.menuId = menuId;
		this.restaurantId = restaurantId;
		this.itemName = itemName;
		this.Description = description;
		this.Price = price;
		this.isAvailable = isAvailable;
		this.rating = rating;
		this.imagePath = imagePath;
	}


	public int getMenuId() {
		return menuId;
	}


	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}


	public int getRestaurantId() {
		return restaurantId;
	}


	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}


	public String getItemName() {
		return itemName;
	}


	public void setItemName(String itemName) {
		this.itemName = itemName;
	}


	public String getDescription() {
		return Description;
	}


	public void setDescription(String description) {
		Description = description;
	}


	public String getPrice() {
		return Price;
	}


	public void setPrice(String price) {
		Price = price;
	}


	public String getIsAvailable() {
		return isAvailable;
	}


	public void setIsAvailable(String isAvailable) {
		this.isAvailable = isAvailable;
	}


	public String getRating() {
		return rating;
	}


	public void setRating(String rating) {
		this.rating = rating;
	}


	public String getImagePath() {
		return imagePath;
	}


	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}


	@Override
	public String toString() {
		return "Menu [menuId=" + menuId + ", restaurantId=" + restaurantId + ", itemName=" + itemName + ", Description="
				+ Description + ", Price=" + Price + ", isAvailable=" + isAvailable + ", rating=" + rating
				+ ", imagePath=" + imagePath + "]";
	}
	
	
	
	
	
}
