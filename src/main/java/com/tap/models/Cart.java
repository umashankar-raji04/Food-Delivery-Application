package com.tap.models;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	 public  Map<Integer, CartItem> cartItems;

	    public Cart() {
	        this.cartItems = new HashMap<>();
	    }

	    public void addItem(CartItem item) {
	      int itemId = item.getId();
	      if(cartItems.containsKey(itemId)) {
	    	  CartItem existingItem  = cartItems.get(itemId);
	    	  existingItem.setQuantity(existingItem.getQuantity()+item.getQuantity());	      
	      }
	      else {
	    	  cartItems.put(itemId,item);
	      }
	      
	    }

	    // Method to update item quantity in cart
	    public void updateItem(int itemId, int quantity) {
	        if(cartItems.containsKey(itemId)) {
	        	if(quantity <= 0) {
	        		cartItems.remove(itemId);
	        	}
	        	else {
	        		cartItems.get(itemId).setQuantity(quantity);
	        	}
	        }
	    }

	    // Method to delete item from cart
	    public void removeItem(int itemId) {
	       cartItems.remove(itemId);
	    }
	    
	    public Double getItemPrice(Double price , int quantity) {
	    	return price*quantity;
	    }
	    
	    public  double getTotalPrice() {
	    	return cartItems.values().stream().mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();
	    }
	    
	    public void clear() {
	    	cartItems.clear();
	    }
	    
	    // Optional: Getter for cartItems map
	    public Map<Integer, CartItem> getCartItems() {
	        return cartItems;
	    }
}