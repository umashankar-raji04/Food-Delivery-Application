package com.tap.utility;

import java.util.List;
import java.util.Scanner;

import com.tap.daoimplementation.MenuDAOImpl;
import com.tap.daoimplementation.OrderDAOImpl;
import com.tap.models.Menu;
import com.tap.models.Order;

public class Launch {

	public static void main(String [] args) {
	
	

			Scanner sc = new Scanner(System.in);
			int userid = sc.nextInt();
			
			OrderDAOImpl impl = new OrderDAOImpl ();
			
			List<Order> order = impl.getOrder(userid);
			
			for(Order m : order) {
			System.out.println(m);
			}
		
	}
	}



/*


//delete 1 menu

	Scanner sc = new Scanner(System.in);
		
		
		System.out.println("enter menu id");
		int menuid = sc.nextInt();

		MenuDAOImpl impl = new MenuDAOImpl();
		
		impl.deleteMenu(menuid);
		

//single menu update 

	Scanner sc = new Scanner(System.in);
		
		
		System.out.println("enter menu id");
		int menuid = sc.nextInt();

		MenuDAOImpl impl = new MenuDAOImpl();
		
		Menu menu  = impl.getMenu(menuid);
		menu.setItemName("valaKaridosa");
		
		impl.updateMenu(menu);
		
		

//update menu 
Scanner sc = new Scanner(System.in);
		
		
		System.out.println("enter menu id");
		int menuid = sc.nextInt();
		sc.nextLine();
		
		System.out.println("enter item name");
		String itemName = sc.nextLine();
		System.out.println("enter description");
		String description = sc.nextLine();
		System.out.println("enter price");
		String price = sc.nextLine();
		System.out.println("enter  isavailable");
		String isavailable = sc.nextLine();
		System.out.println("enter rating");
		String rating = sc.nextLine();
		System.out.println("enter imagepath");
		String imagepath = sc.nextLine();
		
		
		Menu menu = new Menu(menuid,itemName, description, price, isavailable, rating, imagepath);
		
		MenuDAOImpl impl = new MenuDAOImpl();
		
		impl.updateMenu(menu);
		


//get 1 menu

	int menuid = sc.nextInt();

	MenuDAOImpl impl = new MenuDAOImpl();
		
	Menu m= impl.getMenu(menuid);
		
		System.out.println(m);
		





//get all menu

	MenuDAOImpl impl = new MenuDAOImpl();
		
		List<Menu> all = impl.getAllMenu();
		
		for(Menu m : all) {
		System.out.println(m);
		
	}

//insert one menu 
Scanner sc = new Scanner(System.in);


		System.out.println("enter menuid");
		int restaurantId=  sc.nextInt();
		sc.nextLine();
		System.out.println("enter restaurantid");
		int restaurantid=  sc.nextInt();
		sc.nextLine();
		System.out.println("enter itemname");
		String itemname=  sc.nextLine();
		System.out.println("enter description");
		String description =  sc.nextLine();
		System.out.println("enter price");
		String price =  sc.nextLine();
		System.out.println("enter isavailable");
		String isavailable =  sc.nextLine();
		System.out.println("enter Ratings");
		String Rating =  sc.nextLine();
		System.out.println("enter imagePath");
		String imagePath =  sc.nextLine();
		
		Menu menu = new Menu(restaurantId, restaurantid, itemname, description, price, isavailable, Rating, imagePath);
		
		MenuDAOImpl impl = new MenuDAOImpl();
		impl.addMenu(menu);
		



//delete one restaurant 



		Scanner sc = new Scanner(System.in);
		
		int restaurant_id = sc.nextInt();
		
		RestaurantDAOImpl impl = new RestaurantDAOImpl();
		
		impl.deleteRestaurant(restaurant_id);
		
		System.out.println("restaurant deleted");
	
		
	
		



//update restaurant 
	Scanner sc = new Scanner(System.in);
		
		
		
		System.out.println("enter restaurantid");
		int restaurantId=  sc.nextInt();
		sc.nextLine();
		
		System.out.println("enter name");
		String name=  sc.nextLine();
		System.out.println("enter address");
		String address=  sc.nextLine();
		System.out.println("enter Phone");
		String Phone =  sc.nextLine();
		System.out.println("enter cusineType");
		String cusineType=  sc.nextLine();
		System.out.println("enter DeliveryTime");
		String DeliveryTime =  sc.nextLine();
		System.out.println("enter Rating");
		String Rating =  sc.nextLine();
		System.out.println("enter isActive");
		String isActive =  sc.nextLine();
		System.out.println("enter imagePath");
		String imagePath =  sc.nextLine();
		
		Restaurant restaurant = new Restaurant(restaurantId, name, address, Phone, cusineType, DeliveryTime,Rating, isActive, imagePath);
		
		RestaurantDAOImpl impl = new RestaurantDAOImpl();
		impl.updateRestaurant(restaurant);
		

		


//add 1 restaurant 


Scanner sc = new Scanner(System.in);
		
		
		
		System.out.println("enter restaurantid");
		int restaurantId=  sc.nextInt();
		sc.nextLine();
		System.out.println("enter name");
		String name=  sc.nextLine();
		System.out.println("enter address");
		String address=  sc.nextLine();
		System.out.println("enter Phone");
		String Phone =  sc.nextLine();
		System.out.println("enter cusineType");
		String cusineType=  sc.nextLine();
		System.out.println("enter DeliveryTime");
		String DeliveryTime =  sc.nextLine();
		System.out.println("enter AdminUserId");
		int AdminUserId =  sc.nextInt();
		sc.nextLine();
		System.out.println("enter Rating");
		String Rating =  sc.nextLine();
		System.out.println("enter isActive");
		String isActive =  sc.nextLine();
		System.out.println("enter imagePath");
		String imagePath =  sc.nextLine();
		
		Restaurant restaurant = new Restaurant(restaurantId, name, address, Phone, cusineType, DeliveryTime, AdminUserId, Rating, isActive, imagePath);
		
		RestaurantDAOImpl impl = new RestaurantDAOImpl();
		impl.addRestaurant(restaurant);
		
		System.out.println("restaurant added successfully ");

		
		
	//getone restaurant



		Scanner sc = new Scanner(System.in);
			
		int restaurantid = sc.nextInt();	
			
		RestaurantDAOImpl impl = new  RestaurantDAOImpl();
			
		Restaurant res = impl.getRestaurant(restaurantid);
			
			System.out.println(res);
		
		
		
	






//get all restaurant 


	Scanner sc = new Scanner(System.in);
		
		
		
	RestaurantDAOImpl impl = new  RestaurantDAOImpl();
		
		List<Restaurant> all = impl.getAllRestaurant();
		
		for(Restaurant u : all) {
			System.out.println(u);
		}
		



// delete 1 user


		Scanner sc = new Scanner(System.in);
		
		int userid = sc.nextInt();
		
		
		UserDAOImpl impl = new  UserDAOImpl();
		
		impl.deleteUser(userid);
		
		System.out.println("user deleted succesfully");
		
		
		
		

//get all user


		Scanner sc = new Scanner(System.in);
		
		
		
		UserDAOImpl impl = new  UserDAOImpl();
		
		List<User> all = impl.getAllUsers();
		
		for(User u : all) {
			System.out.println(u);
		}
		


//get 1 user


Scanner sc = new Scanner(System.in);
		
		int userid = sc.nextInt();
		
		
		UserDAOImpl impl = new  UserDAOImpl();
		
		User user = impl.getUser(userid);
		

		
		System.out.println(user);


//update 


Scanner sc = new Scanner(System.in);
		
		int userid = sc.nextInt();
		
		
		UserDAOImpl impl = new  UserDAOImpl();
		
		User user = impl.getUser(userid);
		user.setPassword("0000");
		
		impl.updateUser(user);
		

	
		
		System.out.println("updated user successfully");
		
	//add 1 user	
 

	Scanner sc = new Scanner(System.in);
		
		
		
		System.out.println("enter name");
		String name=  sc.nextLine();
		System.out.println("enter username");
		String username=  sc.nextLine();
		System.out.println("enter password");
		String password=  sc.nextLine();
		System.out.println("enter email");
		String email=  sc.nextLine();
		System.out.println("enter phone");
		String phone=  sc.nextLine();
		System.out.println("enter address");
		String address =  sc.nextLine();
		System.out.println("enter role");
		String role =  sc.nextLine();
		
		User user = new User(name, username, password, email, phone, address, role, null, null);
		
		UserDAOImpl impl = new UserDAOImpl();
		impl.addUser(user);
		
		System.out.println("user addded");
		
*/