package emart.stockOperations;
import static java.lang.System.out;
import java.util.*;
public class StockRegister {
		public String[] productNames ={"Pen", "Notebook", "Pencil"};;
		public int[] quantities={10, 5, 8};
		
		public void displayStock(){
			for(int i=0;i<quantities.length;i++){
				int productNumber=0;
				out.println( (productNumber++)+"  "+productNames[i]+" : "+ quantities[i]);
			}
			
		}

		public boolean isValidProductNumber(int productNumber) {
			 return productNumber >= 1 && productNumber <= 3;
		}
		
		public int addStock(int productNumber, int quantity) {
			
			if(isValidProductNumber(productNumber)){
				out.println("Enter product number: "+productNumber);
				out.println("Enter quantity received: "+quantity);
				out.println("Stock added."+productNames[productNumber]+"stock: "+(quantities[productNumber] + quantity));
			}else{
				out.println("Invalid Product Numner ");
			}

        }
		
		public void sellProduct(int productNumber, int quantity) {
			if(isValidProductNumber(productNumber)){
				out.println("Enter product number: "+productNumber);
				out.println("Enter quantity to Sell: "+quantity);
				out.println("Sales Record."+productNames[productNumber]+"stock: "+(quantities[productNumber] - quantity));
			}else{
				out.println("Invalid Product Numner ");
			}
			
			
		}
		
		public void displayOutOfStockProducts(){
			for(int i=0;i<quantities.length;i++) {
				if(quantities[i]==0) {
					out.println("Out-of-stock products:");
					out.println(quantities[i]+" . "+productNames[i]);
				}
			}
		}

}




