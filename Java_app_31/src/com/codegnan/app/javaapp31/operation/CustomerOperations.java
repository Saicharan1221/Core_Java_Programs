package com.codegnan.app.javaapp31.operation;

import com.codegnan.app.javaapp31.entity.Customer;
import com.codegnan.app.javaapp31.exception.InvalidGenderException;
import com.codegnan.app.javaapp31.exception.InvalidIdException;

public class CustomerOperations {
    private Customer[] customers = new Customer[10];

    public CustomerOperations() {
        Customer customer1 = new Customer(1, "Bharat Sharma", 'M');
        Customer customer2 = new Customer(2, "Neha Gupta", 'F');
        Customer customer3 = new Customer(3, "Akansha Jain", 'F');
        Customer customer4 = new Customer(4, "Ankit Verma", 'M');
        Customer customer5 = new Customer(5, "Abhishek Gupta", 'M');

        customers[0] = customer1;
        customers[1] = customer2;
        customers[2] = customer3;
        customers[3] = customer4;
        customers[4] = customer5;
    }

    // ADD SINGLE CUSTOMER
    //public boolean addCustomer(Customer customer) throws InvalidGenderException {
    //public boolean addCustomer(Customer customer) throws InvalidGenderException, InvalidIdException
     public boolean addCustomer(Customer customer)  {
        boolean isAdded = false;

        int customerId = customer.id();
        if (customerId == 0) {
            throw new InvalidIdException("Customer ID must not be 0.");
        } else if (customerId < 0) {
            throw new InvalidIdException("Customer ID must not be negative.");
        }

        char gender = customer.gender();
        if (gender == 'M' || gender == 'm' || gender == 'F' || gender == 'f') {
            for (int index = 0; index < customers.length; index++) {
                if (customers[index] == null) {
                    customers[index] = customer;

                    isAdded = true;

                    break;
                }
            }
        } else if (gender == ' ') {
            throw new InvalidGenderException("Gender must not be blank.");
        } else {
            throw new InvalidGenderException("Gender must be either M/m or F/f.");
        }

        return isAdded;
    }

    // ADD MULTIPLE CUSTOMERS
    public void addCustomers(Customer... inputCustomers) {
        for (int index = 0; index < customers.length; index++) {
            customers[index] = inputCustomers[index];
        }
    }

    // GET ALL CUSTOMERS
    public Customer[] getCustomers() {
        return customers;
    }

    // GET CUSTOMER BASED ON CUSTOMER ID
    public Customer findCustomerById(int customerId) {
        for (Customer customer : customers) {
            if (customer.id() == customerId) {
                return customer;
            }
        }

        return null;
    }

    // UPDATE CUSTOMER NAME BASED ON CUSTOMER ID
    public boolean updateCustomerName(int customerId, String newName) {
        boolean isUpdated = false;

        for (int index = 0; index < customers.length; index++) {
            Customer customer = customers[index];

            if (customer.id() == customerId) {
                customers[index] = new Customer(customerId, newName, customer.gender());

                isUpdated = true;

                break;
            }
        }

        return isUpdated;
    }

    // DELETE CUSTOMER BASED ON CUSTOMER ID
    public boolean deleteCustomer(int customerId) {
        boolean isDeleted = false;

        for (int index = 0; index < customers.length; index++) {
            Customer customer = customers[index];

            if (customer.id() == customerId) {
                customers[index] = null;

                isDeleted = true;

                break;
            }
        }

        return isDeleted;
    }


}
