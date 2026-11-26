package emart.operations;
import static java.lang.System.out;
public class OnlineStoreOperations{
	
	/*String[][][] products={
		{
			{"i7","pavilion 14","INR 49,999"},
				{"i9","pavilion 15","INR 69,999"}
		},
		{
			{"i7","Latitude 4580","INR 49,999"},
				{"i9","Inspiron 7890","INR 89,999"}
		}
	};
*/
	
	String[][][] products;
	public OnlineStoreOperations(){
		products=new String[2][2][3];
		
		//HP Laptops
		products[0][0][0]="i7";
		products[0][0][1]="pavilion 14";
		products[0][0][2]="INR 49,999";
		
		products[0][1][0]="i9";
		products[0][1][1]="pavilion 15";
		products[0][1][2]="INR 69,999";
		
		//Dell Laptops
		products[1][0][0]="i7";
		products[1][0][1]="Latitude 4580";
		products[1][0][2]="INR 49,999";
		
		products[1][1][0]="i9";
		products[1][1][1]="Inspiron 7890";
		products[1][1][2]="INR 89,999";
		
		
	}
	
	
	
	
	
	/*String[][] products;
	public OnlineStoreOperations(){
		products=new String[5][];
		
		products[0]=new  String[2];
		products[0][0]="SKU001";
		products[0][1]="Banana";
		
		products[1]=new  String[3];
		products[1][0]="SKU002";
		products[1][1]="Guava";
		products[1][2]="INR 80";
		
		products[2]=new  String[2];
		products[2][0]="SKU003";
		products[2][1]="Apple";
		
		products[3]=new  String[3];
		products[3][0]="SKU004";
		products[3][1]="Pomegranate";
		products[3][2]="INR 150";
		
		products[4]=new  String[2];
		products[4][0]="SKU005";
		products[4][1]="Grapes";
	}*/
	
	
	
	//2nd way to create an 2d array
	
	
		/*String[][] products={
			  {"SKU001","Banana"},{"SKU002","Guava"},
			  {"SKU003","Apple"},{"SKU004","Pomegranate"},{"SKU005","Grapes"}
		    }; */
	
			  
		
	
	
	/*
	//1st way to create an 2d array
	String[][] products;
	
	public  OnlineStoreOperations(){
		products=new String[5][2];
		
		products[0][0]="SKU001";
		products[0][1]="Banana";
		
		products[1][0]="SKU002";
		products[1][1]="Guava";
		
		products[2][0]="SKU003";
		products[2][1]="Apple";
		
		products[3][0]="SKU004";
		products[3][1]="Pomegranate";
		
		products[4][0]="SKU005";
		products[4][1]="Grapes";
	}*/
	/*public void displayProducts(){
		for(int mainArrIndexNumber1=0;mainArrIndexNumber1<products.length;mainArrIndexNumber1++ ){
		
					String skuCode=products[mainArrIndexNumber1][0];
					String productName=products[mainArrIndexNumber1][1];
					
					out.println("SKU Code: "+skuCode);
					out.println("Product Name: "+productName);
					out.println();
		
		}
	}*/
	/*public void displayProducts(){
		for(int mainArrIndexNumber1=0;mainArrIndexNumber1<products.length;mainArrIndexNumber1++ ){
			for(int innerArrIndexNumber=0;innerArrIndexNumber<products[mainArrIndexNumber1].length;innerArrIndexNumber++){
					String value=products[mainArrIndexNumber1][innerArrIndexNumber];
			
			out.print(value+" \t");
		}
		out.println();
		}
	}*/
	public void displayProducts(){
		for(int mainArrIndexNumber1=0;mainArrIndexNumber1<products.length;mainArrIndexNumber1++ ){
			for(int innerArr1IndexNumber=0;innerArr1IndexNumber<products[mainArrIndexNumber1].length;innerArr1IndexNumber++){
				for(int innerArr2IndexNumber=0;innerArr2IndexNumber<products[mainArrIndexNumber1][innerArr1IndexNumber].length;innerArr2IndexNumber++){

					String value=products[mainArrIndexNumber1][innerArr1IndexNumber][innerArr2IndexNumber];
			
			out.print(value+" \t");
		}
		out.println();
		}
		out.println();
	}
	
	
}
}






	//String[][][] products;
	/*String[][][] products={
		{"17","pavilin 14","INR"},
		{"18","pavilin 15","INR"},
		}
		{
		{"17"," lattitude 14","INR"},
		{"18","longitude 15","INR"},
		}
		};*/
		
		/*String[][] products;
	public OnlineStoreOperations(){
		products=new String[5][];
		
		products[0]=new  String[2];
		products[0][0]="SKU001";
		products[0][1]="Banana";
		
		products[1]=new  String[3];
		products[1][0]="SKU002";
		products[1][1]="Guava";
		products[1][2]="INR 80";
		
		products[2]=new  String[2];
		products[2][0]="SKU003";
		products[2][1]="Apple";
		
		products[3]=new  String[3];
		products[3][0]="SKU004";
		products[3][1]="Pomegranate";
		products[3][2]="INR 150";
		
		products[4]=new  String[2];
		products[4][0]="SKU005";
		products[4][1]="Grapes";
	}



	
	/*public  OnlineStoreOperations() {
		products = new String[2][2][3];
		
		products[0][0][0]="17";
		products[0][0][1]="BANANA";
		products[0][0][2]="BANANA";
		
		products[1][0][0]="14";
		products[1][1][1]="SKU002";
		products[1][1][2]="GUA";


		products[0][0][0]="e";
		products[0][0][1]="SKU003";
		products[0][0][2]="APPLE";
		
		products[1][0][0]="SKU004";
		products[1][1][1]="PROMEGRANATE";
		products[1][1][2]="GUA";*/
		
	//}
	
	/*public  OnlineStoreOperations() {
		products = new String[5][2];
		
		products[0]=new String[2];
		products[0][0]="SKU001";
		products[0][1]="BANANA";
		
		products[1]=new String[3];
		products[1][0]="SKU002";
		products[1][1]="GUA";
		products[1][2]="GUA";
		
		products[2]=new Sring[2];
		products[2][0]="SKU003";
		products[2][1]="APPLE";
		
		products[3]=new String[3];
		products[3][0]="SKU004";
		products[3][1]="PROMEGRANATE";
		products[3][2]="GUA";
		
		products[4]=new Sring[2];
		products[4][0]="SKU005";
		products[4][1]="GRAPES"; */
	
		
		/*String[][] products={
		{"SKU001","BANANA"},
		{"SKU002","APPLE"},
		{"SKU003","GUA"},
		{"SKU004","PROMEGRANATE"},
		{"SKU005","GRAPES"},
		};*/
			
	/*String[][] products;
	
	public  OnlineStoreOperations() {
		products = new String[5][2];
		
		products[0][0]="SKU001";
		products[0][1]="BANANA";
		
		products[1][0]="SKU002";
		products[1][1]="GUA";
		
		products[2][0]="SKU003";
		products[2][1]="APPLE";
		
		products[3][0]="SKU004";
		products[3][1]="PROMEGRANATE";
		
		products[4][0]="SKU005";
		products[4][1]="GRAPES";
	}*/
	
	/*public void displayProducts(){
		for(int mainIndexNum=0;mainIndexNum<products.length;mainIndexNum++){
			for(int innerIndexNum=0;innerIndexNum<products[mainIndexNum].length;innerIndexNum++){
				String value=products[mainIndexNum][innerIndexNum];
				//String skuCode=products[mainIndexNum][0];
				//String productNum=products[mainIndexNum][1];

				//out.println("SKU code : "+skuCode+" ");
				//out.println("Product Num : "+productNum);
				//out.println();
				out.print(value + " ");
			
			}
		}
			
	}*/
	/*public void displayProducts(){
		for(int mainIndexNum=0;mainIndexNum<products.length;mainIndexNum++){
			for(int innerIndexNum=0;innerIndexNum<products[mainIndexNum].length;innerIndexNum++){
				for(int innerIndexNum1=0;innerIndexNum1<products[mainIndexNum].length;innerIndexNum1++){
				String values=products[mainIndexNum][innerIndexNum][innerIndexNum1];
				out.print(values+" ");
				
				}
				out.println();
			}
			
			out.println();
		}
	}*/	
	

//}	