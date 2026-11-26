package com.codegnan.app.javaapp23.ecommerce.entity;
import static java.lang.System.out;
import java.util.*;
/*public class Product {
		private int id;
		private  String name;
		private double price;
		
		public Product() {
			out.println("product 1");
			
		}
		
		public Product(int id ,String name , double price) {
			out.println("product parameter constructor");
			this.id=id;
			this.name=name;
			this.price=price;
			
		}
		public void  setId(int id){
			this.id=id;
		}
		public int getId(){
			return id;
		}
		public void  setName(String name){
			this.name=name;
		}
		public String getName(){
			return name;
		}
		public void  setPrice(double price){
			this.price=price;
		}
		public double getPrice() {
			return price;
		}
		
		
	
}*/

public record Product(int id ,String name ,double price) {
	
	/*public  Product(int id ,String name ,double price){
		this.id=id;
		this.name=name;
		this.price=price;
	}*/
	public Product {
		if(id<=0) {
			throw new IllegalArgumentException("Product id cannot be 0 or less then "); 
		}else if (name==null) {
			throw new IllegalArgumentException("Product name  cannot be null or blank "); 
		}else if(price<=0.0) {
			throw new IllegalArgumentException("Product price cannot be 0.0 or less then "); 
		}
	}
}