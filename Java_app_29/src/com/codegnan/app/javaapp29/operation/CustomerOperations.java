package com.codegnan.app.javaapp29.operation;

import com.codegnan.app.javaapp29.entity.Customer;

public class CustomerOperations {
    private Customer[] customers =new Customer[10];// class type arrays

    public boolean addCustomer(Customer customer) {
        boolean isAdded=false;
        for(int i=0;i<customers.length;i++) {
            if(customers[i]==null){
                customers[i]=customer;

                isAdded=true;
                break;
            }


          /*  int count=0;
            if(count<10){
                customer[i]=customer;
            }else{
                continur;
            }*/
        }
        return isAdded;
    }
    public Customer[] getCustomer(){
        return customers;
    }

    public  Customer findMyId(int customerId){
        for(Customer customer : customers) {
            if(customer.getId() == customerId) {
                return customer;
            }
        }

        return null;
    }

    public boolean updateCustomer(int customerId, String newName) {
        boolean isUpdated=false;

        for(int i=0;i<customers.length;i++) {
            Customer customer=customers[i];
            if(customer.getId() == customerId) {
                customers[i]=new Customer(customerId,newName,customer.getGender());

                isUpdated = true;
                break;
            }
        }

        return isUpdated;
    }
    public boolean deleteCustomer(int customerId) {
        boolean isDeleted=false;

        for(int i=0;i<customers.length;i++) {
            Customer customer=customers[i];
            if(customer.getId() == customerId) {
                customers[i]=null;

                isDeleted = true;
                break;
            }
        }

        return isDeleted;
    }


}
