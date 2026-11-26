import java.util.Scanner;

import static java.lang.System.out;

public class Product {
    public static void main(String[] args){

        var scanner = new Scanner(System.in);

        out.print("Enter the product ID: ");
        int productID = scanner.nextInt();
        scanner.nextLine();

        out.print("Enter the product Name: ");
        String productName = scanner.nextLine();

        out.print("Enter the product quantity: ");
        int product_quantity = scanner.nextInt();

       out.print("Enter the product discount: ");
        double product_discount  = scanner.nextDouble();

        out.print("Enter the product available or not: ");
        String product_available = scanner.next();

       out.print("Enter the product price: ");
        float product_price = scanner.nextFloat();

       out.println("Enter the rating: ");
        byte product_rating = scanner.nextByte();

       out.print("Enter the product code: ");
        String product_code = scanner.next();

        out.print("Enter the product companycode: ");
        char product_companycode = scanner.next().charAt(0);

        scanner.nextLine();
        out.print("Enter the product description: ");
        String product_description = scanner.nextLine();

        double discount_price = product_price - product_price * product_discount;

        String productInformation = "Product[";
        productInformation += "ProductID: " + productID;
        productInformation += ", Product Name: " + productName;
        productInformation += ", Product quantity: " + product_quantity;
        productInformation += ", Product discount: " + product_discount;
        productInformation += ", Product available: " + product_available;
        productInformation += ", Product price: " + product_price;
        productInformation += ". Product price after discount:" + discount_price;
        productInformation += ", Product Rating: " + product_rating;
        productInformation += ", Product code: " + product_code;
        productInformation += ", Product comapanycode: " + product_companycode;
        productInformation += ", Product description: " + product_description;
        productInformation += "]";

        out.println(productInformation);
        /*Scanner sc=new Scanner(System.in);
        out.println("enter the Product");
        int productId=sc.nextInt();
        out.println("enter product quantityt");
        int productQuantity =sc.nextInt();
        out.println("enter the discount");
        double discount = sc.nextDouble();
        out.println("is product available : ");
        boolean productAvailable=sc.nextBoolean();
        out.println("Enter the price of Product ");
        double price=sc.nextDouble();
        out.println(" Enter thr productCode : ");
        String productCode=sc.next();
        out.println("productCompany Code : ");
        String productCompanyCode=sc.next();
        sc.nextLine();
        out.println("Enter thr product discription ");
        String productDiscription=sc.nextLine();


        out.println(productId);
        out.println(productQuantity);
        out.println("Discount :"+discount + "%  after discount "+(price/discount)*100);
        out.println(productAvailable);
        out.println(productCode);
        out.println(productCompanyCode);
        out.println(productDiscription);*/











    }
}
