package main;
import static java.lang.System.out;
import ecommerce.Product;   one type  of  method of  accesing the package
//import ecommerce.*;  // other type  of  method of  accesing the package
import ecommerce.Cart;
import mathematics.Addition;
import mathematics.Division;
import banking.SavingAmount;
import banking.CreditCard; 
public class Program1{
	public static void main(String[] args){
		
		Product product =new Product();
		Cart cart =new Cart();
		Addition addition =new Addition();
		Division division = new Division();
		SavingAmount savingAmount =new SavingAmount();
		CreditCard creditCard =new CreditCard();
		
		product.operation1();
		cart.operation1();
		addition.operation1();
		division.operation1();
		savingAmount.operation1();
		creditCard.operation1();
		
		
	}
}