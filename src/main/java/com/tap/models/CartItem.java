package com.tap.models;


public class CartItem {
    private int id;
    private int restaurantId;
    private String name;
    private int quantity;
    private Double price;

    // Constructor
    public CartItem() {
    }

    public CartItem(int id,int restaurantId, String name, int quantity, Double price) {
        this.id = id;
        this.restaurantId=restaurantId;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        
    }

    // Getters and Setters
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }


    public Double getTotalPrice() {
        Cart cart= new Cart();
    	return  cart.getTotalPrice();
    }

  
	@Override
	public String toString() {
		return "CartItem [id=" + id + ", restaurantId=" + restaurantId + ", name=" + name + ", quantity=" + quantity
				+ ", price=" + price + "]";
	}

	
    
    
}