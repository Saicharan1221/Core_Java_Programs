package com.codegnan.app.javaapp38.service;

import com.codegnan.app.javaapp38.entity.Product;

import java.util.ArrayList;
import java.util.HashSet;

public class ProductService2 {
    private HashSet<Product> productset = new HashSet<>();
    public boolean addProduct(Product product){
        boolean isAdded= productset.add(product);

        return isAdded;

    }

    public HashSet<Product> getProducts(){

        return productset;
    }

    public Product findProductById(int productId){
        for(Object obj:productset){
            Product product=(Product) obj;
            if(product.id()==productId){
                return product;
            }
        }
        return null;
    }
    public boolean updateProduct(int productId,double newPrice) {
        boolean isUpdated = false;

        Product existingProduct = null;
        for (Object object : productset) {
            Product product = (Product) object;

            if (product.id() == productId) {
                existingProduct = product;

                break;
            }
        }
        if (existingProduct != null) {
            var updatedProduct = new Product(existingProduct.id(), existingProduct.name(), newPrice,
                    existingProduct.dataOfMagmifacture(), existingProduct.expiryDate());
            var isRemoved = productset.remove(existingProduct);
            if (isRemoved) {
                boolean isAdded = productset.add(updatedProduct);
                if (isAdded) {
                    isUpdated = true;
                } else {
                    productset.add(existingProduct);
                }
            }
        }

        return isUpdated;

    }


    public boolean deleteProduct(int productId){
        boolean isRemoved=false;

        Product existingProduct=null;
        for(Object object:productset){
            Product product=(Product) object;

            if(product.id()==productId){
                existingProduct=product;

                break;
            }
        }
        if(existingProduct!=null){
            isRemoved=productset.remove(existingProduct);
        }

        return isRemoved;
    }
}
