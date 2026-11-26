package com.codegnan.app.javaapp29.program;
import com.codegnan.app.javaapp29.entity.Customer;
import com.codegnan.app.javaapp29.operation.CustomerOperations;

import static java.lang.System.out;

public class MainProgram1 {
    public static void main(String[] args) {
        CustomerOperations  customerOperations=new CustomerOperations();
        Customer customer1=new Customer(101,"sunny",'M');
        boolean  isCustomerAdded=customerOperations.addCustomer(customer1);
        out.println(isCustomerAdded);
        Customer customer2=new Customer(102,"avarun",'M');
        isCustomerAdded=customerOperations.addCustomer(customer2);
        out.println(isCustomerAdded);
        Customer customer3=new Customer(103,"srikanth",'M');
        isCustomerAdded=customerOperations.addCustomer(customer3);
        out.println(isCustomerAdded);

        Customer customer4=new Customer(104,"ramya",'F');
        isCustomerAdded=customerOperations.addCustomer(customer4);
        out.println(isCustomerAdded);
        Customer customer5=new Customer(105,"latha",'F');
        isCustomerAdded=customerOperations.addCustomer(customer5);
        out.println(isCustomerAdded);
        Customer customer6=new Customer(106,"mahi",'M');
        isCustomerAdded=customerOperations.addCustomer(customer6);
        out.println(isCustomerAdded);
        Customer customer7=new Customer(107,"ajay",'M');
        isCustomerAdded=customerOperations.addCustomer(customer7);
        out.println(isCustomerAdded);
        Customer customer8=new Customer(108,"geetha",'F');
        isCustomerAdded=customerOperations.addCustomer(customer8);
        out.println(isCustomerAdded);
        Customer customer9=new Customer(109,"laxman",'M');
        isCustomerAdded=customerOperations.addCustomer(customer9);
        out.println(isCustomerAdded);
        Customer customer10=new Customer(110,"setha",'F');
        isCustomerAdded=customerOperations.addCustomer(customer10);
        out.println(isCustomerAdded);
        Customer customer11=new Customer(111,"ram",'M');
        isCustomerAdded=customerOperations.addCustomer(customer11);
        out.println(isCustomerAdded);
        Customer[] customers=customerOperations.getCustomer();
        for(Customer customer:customers) {
            out.println(customer);
        }

        boolean iscustomerNameUpdtaed=customerOperations.updateCustomer(106,"Vishnu");
        if(iscustomerNameUpdtaed){
            out.println("customer name updated Succesfully");
        }
        else {
            out.println("customer name not updated succesfully");
        }



           /* boolean iscustomerDeleted=customerOperations.deleteCustomer(106);
        if(iscustomerDeleted){
            out.println("customer deleted succesfully");
        }
        else {
            out.println("customer not deleted ");
        }*/

        customers = customerOperations.getCustomer();
        for(Customer customer : customers){
            out.println(customer);
        }

        out.println();



        Customer customer = customerOperations.findMyId(101);
        if (customer==null){
            out.println("customer is null");
        }else {
            out.println("Customer found :");
            out.println("Customer id :"+customer.getId());
            out.println("Customer name :"+customer.getName());
            out.println("Customer gender :"+customer.getGender());
        }


       /* Customer customer = new Customer(101, "maggi", 'M');
        customer = new Customer(102, "yeppi", 'M');
        customer = new Customer(103, "maggi", 'f');
        customer = new Customer(104, "maggi", 'M');
        customer = new Customer(105, "maggi", 'f');
        customer = new Customer(106, "maggi", 'M');
        customer = new Customer(107, "maggi", 'f');
        customer = new Customer(108, "maggi", 'M');
        customer = new Customer(109, "maggi", 'f');
        customer = new Customer(110, "maggi", 'M');
        customer = new Customer(111, "maggi", 'f');

        CustomerOperations customers = new CustomerOperations();
        boolean isCustomerAdded = customers.equals(customer);
        customers.addCustomer(isCustomerAdded);

        //out.println(customers);*/

    }



}


