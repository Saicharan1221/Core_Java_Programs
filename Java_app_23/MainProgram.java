package com.codegnan.app.javaapp23.program;
import com.codegnan.app.javaapp23.ecommerce.entity.Product;
import static java.lang.System.out;
public class MainProgram{
	public static void main(String[] args){
		//Product product=new Product();
		
		//Product product=new Product(101,null,15);
		//Product product2=new Product(101,null,15);
		Product product3=new Product(101,"Maggi, Vegetable Noodles",15.0);
		
		out.println("Created sucessfully ");
		/*product.setId(101);
		product.setName("Maggi, Vegetable Noodles");
		product.setPrice(15);*/
		
		/*int productId=product.id();
		String productName=product.name();
		double productPrice=product.price();
		
		out.println("Product ID : " +productId);
		out.println("Product Name : " +productName);
		out.println("Product Price : " +productPrice); */
		
		
		
	}
	
}