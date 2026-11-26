package com.codegnan.app.javaAssignment.entityOperations;

import com.codegnan.app.javaAssignment.entity.Product;

public class ProductOperations {
    private Product[] products =new Product[10];// class type arrays

    public ProductOperations() {
        Product product1 = new Product(1,"Laptop",50000.00);
        Product product2 = new Product(2,"Wireless Mouse",750.00);
        Product product3 = new Product(3,"Mechanical Keyboard",2500.00);
        Product product4 = new Product(4,"Monitor",12500.00);
        Product product5 = new Product(5,"USB-C Hub",1800.00);


        products[0] = product1;
        products[1] = product2;
        products[2] = product3;
        products[3] = product4;
        products[4] = product5;
    }
    // add Products
    public boolean addProducts(Product product) {
        boolean isAdded=false;
        for(int i=0;i<products.length;i++) {
            if(products[i]==null){
                products[i]=product;

                isAdded=true;
                break;
            }
        }
        return isAdded;
    }
    // adding multiple products
    public void addMulProducts(Product... inputProducts){
        for(int i=0;i<inputProducts.length;i++){
            products[i]=inputProducts[i];
        }

    }
    //Retrieve All Products
    public Product[] getProducts(){
        return products;
    }


    public Product findProductById(int productId) {
        for (Product product : products) {
            if (product.id() == productId) {
                return product;
            }
        }

        return null;
    }

    // UPDATE CUSTOMER Price BASED ON Product ID
    public boolean updateProductPrice(int productId, double newPrice) {
        boolean isUpdated = false;

        for (int index = 0; index < products.length; index++) {
            Product customer = products[index];

            if (customer.id() == productId) {
                products[index] = new Product(productId, customer.name(), newPrice);

                isUpdated = true;

                break;
            }
        }

        return isUpdated;
    }

    // DELETE CUSTOMER BASED ON CUSTOMER ID
    public boolean deleteProduct(int productId) {
        boolean isDeleted = false;

        for (int index = 0; index < products.length; index++) {
            Product product = products[index];

            if (product.id() == productId) {
                products[index] = null;

                isDeleted = true;

                break;
            }
        }

        return isDeleted;
    }




}
