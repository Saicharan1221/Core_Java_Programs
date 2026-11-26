package com.codegnan.app.javaapp38.service;

import com.codegnan.app.javaapp38.entity.Product;

import java.util.ArrayList;

public class ProductService {
    private ArrayList<Product> productList = new ArrayList<>();
    public boolean addProduct(Product product){
        boolean isAdded= productList.add(product);

        return isAdded;

    }

    public ArrayList getProductList(){
        return productList;
    }

    public Product findProductById(int productId){
        for(Object obj:productList){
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
        for (Object object : productList) {
            Product product = (Product) object;

            if (product.id() == productId) {
                existingProduct = product;

                break;
            }
        }
        if (existingProduct != null) {
            var updatedProduct = new Product(existingProduct.id(), existingProduct.name(), newPrice,
                    existingProduct.dataOfMagmifacture(), existingProduct.expiryDate());
            var isRemoved = productList.remove(existingProduct);
            if (isRemoved) {
                boolean isAdded = productList.add(updatedProduct);
                if (isAdded) {
                    isUpdated = true;
                } else {
                    productList.add(existingProduct);
                }
            }
        }

        return isUpdated;

    }


    public boolean deleteProduct(int productId){
        boolean isRemoved=false;

        Product existingProduct=null;
        for(Object object:productList){
            Product product=(Product) object;

            if(product.id()==productId){
                existingProduct=product;

                break;
            }
        }
        if(existingProduct!=null){
            isRemoved=productList.remove(existingProduct);
        }

        return isRemoved;
    }
   /* public boolean updateProductById(int productId, double newPrice){
        boolean isUpdated = false;
        Product updateProduct=null;

        Product existingProduct=null;

        for(Object obj:productList){
            Product product=(Product) obj;

            if(product.id()==productId){
                existingProduct=product;
                break;
            }

           /* if(product.id()==productId){
                updateProduct=new Product(product.id(),
                        product.name(),
                        newPrice,product.
                        dataOfMagmifacture(),
                        product.expiryDate());

            }
        }*/
           /* if(existingProduct!=null){
        var updatedProduct=new Product(existingProduct.id(),existingProduct.name(),newPrice,
                existingProduct.dataOfMagmifacture(),existingProduct.expiryDate());
        var isRemoved=productList.remove(existingProduct);
        if(isRemoved){
            boolean isAdded=productList.add(updatedProduct);
            if(isAdded){
                isUpdated=true;
            }else{
                productList.add(existingProduct);
            }
        }
    }

            return isUpdated;
    }*/

}
