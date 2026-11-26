package com.codegnan.app.javaapp30.program;
import com.codegnan.app.javaapp30.entity.Customer;
import com.codegnan.app.javaapp30.exception.InvalidGenderException;
import com.codegnan.app.javaapp30.exception.InvalidIdException;
import com.codegnan.app.javaapp30.operation.CustomerOperations;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args) {
        out.println("main started");

        CustomerOperations customerOperations = new CustomerOperations();

        //Customer newCustomer = new Customer(6, "Akshat Kumar", 'M');
        //Customer newCustomer = new Customer(6, "Akshat Kumar", 'm');
        //Customer newCustomer = new Customer(6, "Akansha Jain", 'F');
        //Customer newCustomer = new Customer(6, "Akansha Jain", 'f');
        Customer newCustomer = new Customer(-6, "Akansha Jain", 'A');
        //Customer newCustomer = new Customer(6, "Akansha Jain", 'X');

        boolean isCustomerAdded = false;
        boolean valid=true;
        try {
            isCustomerAdded = customerOperations.addCustomer(newCustomer);
        } catch (InvalidGenderException invalidGenderException) {
            /*String exMsg = invalidGenderException.getMessage();
            out.println(exMsg);*/

            invalidGenderException.printStackTrace();
            valid=false;
        }
        try {
            isCustomerAdded = customerOperations.addCustomer(newCustomer);
        } catch (InvalidIdException invalidIdException) {
            /*String exMsg = invalidGenderException.getMessage();
            out.println(exMsg);*/

            invalidIdException.printStackTrace();
            valid=false;
        }/*catch (InvalidIdException invalidCustomerIdException) {
            invalidCustomerIdException.printStackTrace();
        }*/
        if(!valid){
            return;
        }
        if (isCustomerAdded) {
            out.println("Customer added successfully");
        } else  {
            out.println("Customer not added successfully");
        }

        out.println();
        out.println("====================");
        out.println("   CUSTOMERS LIST   ");
        out.println("====================");
        Customer[] customers = customerOperations.getCustomers();
        for (Customer customer : customers) {
            out.println(customer);
        }

        out.println("main ended");
    }

}


