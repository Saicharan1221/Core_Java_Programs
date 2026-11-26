package com.codegnan.app.javaapp35.program;

import com.codegnan.app.javaapp35.entity.Product;
import com.codegnan.app.javaapp35.service.ProductService;

import java.time.LocalDate;
import java.util.Scanner;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args){
        ProductService productService = new ProductService();

        boolean isCopiedAndPasted = productService.copyPaste("C:\\saicharan\\JAVA-codegnan\\Practice-Session\\Session-5\\Program1.java","C:\\company-data\\Employee.txt");
        if (isCopiedAndPasted) {
            out.println("Copied and Paste successfully");
        } else {
            out.println("Copied and Paste unsuccessful");
        }

        //String fileContents = employeeService.readFile("C:\\Arvind\\Codegnan\\Batches\\CDG-HYD-JFS-060\\Classroom Examples\\java-app-13\\BaseTwoDShape.java");
        //String fileContents = employeeService.readFile("C:\\company-data\\Employee.txt");
        String fileContents = productService.readFile2("C:\\company-data\\Employee.txt");
        out.println(fileContents);

        Product product = productService.readProduct();
        if (product != null) {
            out.println("Employee found");

            int employeeId = product.id();
            String name = product.name();
            double price=product.price();
            LocalDate dateOfMag = product.dateOfManufacture();
            LocalDate dateOfExp = product.dateOfExpiry();
            out.println("Employee ID: " + employeeId);
            out.println("Name: " + name);
            out.println("Product price : "+price);
            out.println("Date of Magnifacture : " + dateOfMag);
            out.println("Date of Expiry :"+dateOfExp);
        } else {
            out.println("Employee not found");
        }

        // TAKE INPUT EMPLOYEE DETAILS
        var scanner = new Scanner(System.in);

        out.print("Enter Employee ID: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine();
        out.print("Enter Name: ");
        String name = scanner.nextLine();
        out.print("Enter the Price of Product : ");
        double price=scanner.nextInt();
        out.print("Enter the product of date Of Manufacture :");
        String dom = scanner.next();
        LocalDate dateOfMagnifacture = LocalDate.parse(dom);


        out.print("Enter Date of  Expiry ");
        String doe=scanner.next();
        LocalDate dateOfExpiry= LocalDate.parse(doe);

        // CREATE EMPLOYEE OBJECT AND STORE DATA
        product = new Product(employeeId, name,price,dateOfMagnifacture,dateOfExpiry);

        boolean isEmployeeAdded = productService.addProduct3(product);
        if (isEmployeeAdded) {
            out.println("Employee added successfully");
        } else {
            out.println("Error adding employee");
        }

        productService = new ProductService();
        productService.readFile("C:\\company-data\\Product.txt");






        Product product = new Product(id, name , price,);
        ProductService productService = new ProductService();
        boolean isEmployeeAdded=productService.(product);

        if(isEmployeeAdded){
            out.println("employee added");
        }else{
            out.println("empployee not added");
        }
        productService.findProductById(101);
        ProductService productService = new ProductService();

        //new AddEmployeeScreen(employeeService);
        //new DeleteEmployeeScreen(employeeService);
    }
}
