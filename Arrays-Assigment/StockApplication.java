package emart.stockOperations;
import emart.stockOperations.StockRegister;
import java.util.Scanner;
import static java.lang.System.out;
public class StockApplication{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		
		StockRegister stockRegister = new StockRegister();
		int choice;
		
		out.println("SHOP STOCK REGISTER ");
		out.print("""
		Enter 1, for Display stock,
		Enter 2, for Add stock,
		Enter 3, for Sell product,
		Enter 4, for Display out-of-stock products,
		Enter 5,for Exit;
		""");
		out.println();
		out.println("Enter Your Choice : ");
		choice=sc.nextInt();
		
		while(choice!=5) {
			
		if(choice==1) {
			stockRegister.displayStock();
		} else if(choice==2) {
			out.println("Enter product number: ");
			int productNumber =sc.nextInt();
			
			out.println("Enter quantity received: ");
			int quantity=sc.nextInt();
			stockRegister.addStock(productNumber,quantity);
		}else if(choice==3) {
			out.println("Enter product number: ");
			int productNumber =sc.nextInt();
			out.println("Enter quantity received: ");
			int quantity=sc.nextInt();
			stockRegister.sellProduct(productNumber,quantity);
			
		}else if(choice==4) {
			stockRegister.displayOutOfStockProducts();
			
		}
		 out.println("Enter Your Choice : ");
            choice = sc.nextInt();	
	}
		out.println("! THANK YOU");
	}
}	











