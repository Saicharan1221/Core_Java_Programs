package com.codegnan.app.javaapp41.service;

import com.codegnan.app.javaapp41.entity.Product;

import java.util.*;

import static java.lang.System.i855/////n;
import static java.lang.System.out;

public class ProductService {
    // private ArrayList<Product> productList = new ArrayList<>(); //ARRAYLIST
    //  private LinkedList<Product> productList = new LinkedList<>();   //LINKEDLIST
    private List<Product> productList = new ArrayList<>();

    public ProductService(){
        productList.add(new Product(1, "Wireless Earbuds", "Electronics", "Audio", 49.99));
        productList.add(new Product(2, "Bluetooth Speaker", "Electronics", "Audio", 79.99));
        productList.add(new Product(3, "Over-Ear Headphones", "Electronics", "Audio", 129.99));
        productList.add(new Product(4, "Soundbar", "Electronics", "Audio", 199.99));
        productList.add(new Product(5, "Studio Microphone", "Electronics", "Audio", 89.99));
        productList.add(new Product(6, "Wired Earphones", "Electronics", "Audio", 19.99));
        productList.add(new Product(7, "USB-C Hub", "Electronics", "Accessories", 34.99));
        productList.add(new Product(8, "Laptop Stand", "Electronics", "Accessories", 45.00));
        productList.add(new Product(9, "Wireless Mouse", "Electronics", "Accessories", 29.99));
        productList.add(new Product(10, "Mechanical Keyboard", "Electronics", "Accessories", 89.99));
        productList.add(new Product(11, "Cotton T-Shirt", "Clothing", "Men's Wear", 19.99));
        productList.add(new Product(12, "Slim Fit Jeans", "Clothing", "Men's Wear", 49.99));
        productList.add(new Product(13, "Hooded Sweatshirt", "Clothing", "Men's Wear", 39.99));
        productList.add(new Product(14, "Formal Blazer", "Clothing", "Men's Wear", 120.00));
        productList.add(new Product(15, "Cargo Shorts", "Clothing", "Men's Wear", 29.99));
        productList.add(new Product(16, "Polo Shirt", "Clothing", "Men's Wear", 25.00));
        productList.add(new Product(17, "Floral Summer Dress", "Clothing", "Women's Wear", 55.00));
        productList.add(new Product(18, "High-Waist Leggings", "Clothing", "Women's Wear", 35.00));
        productList.add(new Product(19, "Knitted Cardigan", "Clothing", "Women's Wear", 45.00));
        productList.add(new Product(20, "Denim Jacket", "Clothing", "Women's Wear", 65.00));
        productList.add(new Product(21, "Non-Stick Frying Pan", "Home & Kitchen", "Cookware", 39.99));
        productList.add(new Product(22, "Stainless Steel Pot", "Home & Kitchen", "Cookware", 49.99));
        productList.add(new Product(23, "Cast Iron Skillet", "Home & Kitchen", "Cookware", 44.99));
        productList.add(new Product(24, "Chef Knife", "Home & Kitchen", "Cookware", 59.99));
        productList.add(new Product(25, "Cutting Board", "Home & Kitchen", "Cookware", 19.99));
        productList.add(new Product(26, "Silicone Spatula Set", "Home & Kitchen", "Cookware", 14.99));
        productList.add(new Product(27, "Scented Candle", "Home & Kitchen", "Decor", 18.50));
        productList.add(new Product(27, "Scented Candle", "Home & Kitchen", "Decor", 18.50));
        productList.add(new Product(28, "Wall Art Canvas", "Home & Kitchen", "Decor", 45.00));
        productList.add(new Product(29, "Throw Pillow", "Home & Kitchen", "Decor", 22.00));
        productList.add(new Product(30, "Ceramic Vase", "Home & Kitchen", "Decor", 32.00));
        productList.add(new Product(31, "Yoga Mat", "Sports & Outdoors", "Fitness Equipment", 25.00));
        productList.add(new Product(32, "Dumbbell Set", "Sports & Outdoors", "Fitness Equipment", 89.99));
        productList.add(new Product(33, "Resistance Bands", "Sports & Outdoors", "Fitness Equipment", 15.99));
        productList.add(new Product(34, "Jump Rope", "Sports & Outdoors", "Fitness Equipment", 12.00));
        productList.add(new Product(35, "Exercise Ball", "Sports & Outdoors", "Fitness Equipment", 29.99));
        productList.add(new Product(36, "Pull-up Bar", "Sports & Outdoors", "Fitness Equipment", 39.99));
        productList.add(new Product(37, "Camping Tent", "Sports & Outdoors", "Outdoor Gear", 150.00));
        productList.add(new Product(38, "Sleeping Bag", "Sports & Outdoors", "Outdoor Gear", 65.00));
        productList.add(new Product(39, "Hiking Backpack", "Sports & Outdoors", "Outdoor Gear", 85.00));
        productList.add(new Product(40, "Water Bottle", "Sports & Outdoors", "Outdoor Gear", 20.00));
        productList.add(new Product(41, "Mystery Novel", "Books & Stationery", "Fiction", 14.99));
        productList.add(new Product(42, "Sci-Fi Epic", "Books & Stationery", "Fiction", 18.99));
        productList.add(new Product(43, "Fantasy Adventure", "Books & Stationery", "Fiction", 16.50));
        productList.add(new Product(44, "Historical Romance", "Books & Stationery", "Fiction", 12.99));
        productList.add(new Product(45, "Thriller Book", "Books & Stationery", "Fiction", 15.00));
        productList.add(new Product(46, "Classic Literature", "Books & Stationery", "Fiction", 10.99));
        productList.add(new Product(47, "Notebook", "Books & Stationery", "Office Supplies", 6.99));
        productList.add(new Product(48, "Ballpoint Pens (Pack)", "Books & Stationery", "Office Supplies", 8.99));
        productList.add(new Product(49, "Desk Organizer", "Books & Stationery", "Office Supplies", 19.99));
        productList.add(new Product(50, "Sticky Notes", "Books & Stationery", "Office Supplies", 4.99));
        productList.add(new Product(29, "Throw Pillow", "Home & Kitchen", "Decor", 22.00));
        productList.add(new Product(30, "Ceramic Vase", "Home & Kitchen", "Decor", 32.00));
        productList.add(new Product(31, "Yoga Mat", "Sports & Outdoors", "Fitness Equipment", 25.00));
        productList.add(new Product(32, "Dumbbell Set", "Sports & Outdoors", "Fitness Equipment", 89.99));
        productList.add(new Product(33, "Resistance Bands", "Sports & Outdoors", "Fitness Equipment", 15.99));
        productList.add(new Product(34, "Jump Rope", "Sports & Outdoors", "Fitness Equipment", 12.00));
        productList.add(new Product(35, "Exercise Ball", "Sports & Outdoors", "Fitness Equipment", 29.99));
        productList.add(new Product(36, "Pull-up Bar", "Sports & Outdoors", "Fitness Equipment", 39.99));
        productList.add(new Product(37, "Camping Tent", "Sports & Outdoors", "Outdoor Gear", 150.00));
        productList.add(new Product(38, "Sleeping Bag", "Sports & Outdoors", "Outdoor Gear", 65.00));
        productList.add(new Product(39, "Hiking Backpack", "Sports & Outdoors", "Outdoor Gear", 85.00));
        productList.add(new Product(40, "Water Bottle", "Sports & Outdoors", "Outdoor Gear", 20.00));
        productList.add(new Product(41, "Mystery Novel", "Books & Stationery", "Fiction", 14.99));
        productList.add(new Product(42, "Sci-Fi Epic", "Books & Stationery", "Fiction", 18.99));
        productList.add(new Product(43, "Fantasy Adventure", "Books & Stationery", "Fiction", 16.50));
        productList.add(new Product(44, "Historical Romance", "Books & Stationery", "Fiction", 12.99));
        productList.add(new Product(45, "Thriller Book", "Books & Stationery", "Fiction", 15.00));
        productList.add(new Product(46, "Classic Literature", "Books & Stationery", "Fiction", 10.99));
        productList.add(new Product(47, "Notebook", "Books & Stationery", "Office Supplies", 6.99));
        productList.add(new Product(48, "Ballpoint Pens (Pack)", "Books & Stationery", "Office Supplies", 8.99));
        productList.add(new Product(49, "Desk Organizer", "Books & Stationery", "Office Supplies", 19.99));
        productList.add(new Product(50, "Sticky Notes", "Books & Stationery", "Office Supplies", 4.99));
    }


    //LinkedHashMap  method  for  retriew the  pairs values
    public Map<String , Double> getProductsWithNameAndPrice(){    // LinkedHashMap
        Map<String, Double> productsMap = new LinkedHashMap<>();

        for(Product product : productList){
            String name=product.name();
            double price=product.price();

            productsMap.put(name,price);

        }

        return productsMap;
    }

    public double getProductPrice(String productName,Map<String , Double> productMaps){
        double price=0.0;

        Double priceObj =productMaps.get(productName);
        if(priceObj != null){
            price=priceObj.doubleValue();
        }


        return price;
    }
     

    //  Hash Map  methods  for  key values pairs to retriew
    /*public Map<String , Double> getProductsWithNameAndPrice(){   //  HashMap
        Map<String, Double> productsMap = new HashMap();

        for(Product product : productList){
            String name=product.name();
            double price=product.price();

            productsMap.put(name,price);

        }

        return productsMap;
    }*/





    public boolean addProduct(Product product){
        boolean isAdded= productList.add(product);

        return isAdded;

    }

    public List<Product> getProductList(){
        return productList;
    }

    public Product findProductById(int productId){
        for(Product product:productList){
            //Product product=(Product) obj; not need  for  downCaste
            if(product.id()==productId){
                return product;
            }
        }
        return null;
    }

    public ArrayList<Product> findProductByCategory(String category){
        ArrayList<Product> catogeryProduct=new ArrayList<>();
        for(Product product:productList){
            if(product.catotogery().equals(category)){

                catogeryProduct.add(product);
            }
        }
        return catogeryProduct;
    }

    public ArrayList<Product> findProductBySubCategory(String categoryName,String subCategoryName){
        ArrayList<Product> subCatogeryProduct=new ArrayList<>();
        for(Product product:productList){
            if(product.catotogery().equals(categoryName) && product.subCatogery().equals(subCategoryName)){

                subCatogeryProduct.add(product);
            }
        }
        return subCatogeryProduct;
    }




    public boolean updateProduct(int productId,double newPrice) {
        boolean isUpdated = false;

        Iterator<Product> iterator=productList.iterator();
        while(iterator.hasNext()){
            Product product = iterator.next();

            if(product.id() == productId){
                var updatedProduct = new Product(product.id(), product.name(),
                        product.catotogery(), product.subCatogery(),newPrice);
                iterator.remove();

                isUpdated=productList.remove(updatedProduct);
            }
        }

        /*Product existingProduct = null;
        for (Product product : productList) {
            //Product product = (Product) object;

            if (product.id() == productId) {
                existingProduct = product;

                break;
            }
        }
        if (existingProduct != null) {
            var updatedProduct = new Product(existingProduct.id(), existingProduct.name(),
                    existingProduct.catotogery(), existingProduct.subCatogery(),newPrice);
            var isRemoved = productList.remove(existingProduct);
            if (isRemoved) {
                boolean isAdded = productList.add(updatedProduct);
                if (isAdded) {
                    isUpdated = true;
                } else {
                    productList.add(existingProduct);
                }
            }
        }*/

        return isUpdated;

    }


    public boolean deleteProduct(int productId){
        boolean isRemoved=false;
        Iterator<Product> iterator=productList.iterator();
        while(iterator.hasNext()){
            Product product = iterator.next();
            if(product.id()==productId){
               iterator.remove();
               isRemoved=true;

                break;
            }

            //out.println(product);
        }

        /*Product existingProduct=null;
        for(Product product:productList){
            //Product product=(Product) object;

            if(product.id()==productId){
                existingProduct=product;

                break;
            }
        }
        if(existingProduct!=null){
            isRemoved=productList.remove(existingProduct);
        }*/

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
    }

    /*private Vector<Product> productList = new Vector<>();   //   Vector

    public ProductService(){
        productList.add(new Product(1, "Wireless Earbuds", "Electronics", "Audio", 49.99));
        productList.add(new Product(2, "Bluetooth Speaker", "Electronics", "Audio", 79.99));
        productList.add(new Product(3, "Over-Ear Headphones", "Electronics", "Audio", 129.99));
        productList.add(new Product(4, "Soundbar", "Electronics", "Audio", 199.99));
        productList.add(new Product(5, "Studio Microphone", "Electronics", "Audio", 89.99));
        productList.add(new Product(6, "Wired Earphones", "Electronics", "Audio", 19.99));
        productList.add(new Product(7, "USB-C Hub", "Electronics", "Accessories", 34.99));
        productList.add(new Product(8, "Laptop Stand", "Electronics", "Accessories", 45.00));
        productList.add(new Product(9, "Wireless Mouse", "Electronics", "Accessories", 29.99));
        productList.add(new Product(10, "Mechanical Keyboard", "Electronics", "Accessories", 89.99));
        productList.add(new Product(11, "Cotton T-Shirt", "Clothing", "Men's Wear", 19.99));
        productList.add(new Product(12, "Slim Fit Jeans", "Clothing", "Men's Wear", 49.99));
        productList.add(new Product(13, "Hooded Sweatshirt", "Clothing", "Men's Wear", 39.99));
        productList.add(new Product(14, "Formal Blazer", "Clothing", "Men's Wear", 120.00));
        productList.add(new Product(15, "Cargo Shorts", "Clothing", "Men's Wear", 29.99));
        productList.add(new Product(16, "Polo Shirt", "Clothing", "Men's Wear", 25.00));
        productList.add(new Product(17, "Floral Summer Dress", "Clothing", "Women's Wear", 55.00));
        productList.add(new Product(18, "High-Waist Leggings", "Clothing", "Women's Wear", 35.00));
        productList.add(new Product(19, "Knitted Cardigan", "Clothing", "Women's Wear", 45.00));
        productList.add(new Product(20, "Denim Jacket", "Clothing", "Women's Wear", 65.00));
        productList.add(new Product(21, "Non-Stick Frying Pan", "Home & Kitchen", "Cookware", 39.99));
        productList.add(new Product(22, "Stainless Steel Pot", "Home & Kitchen", "Cookware", 49.99));
        productList.add(new Product(23, "Cast Iron Skillet", "Home & Kitchen", "Cookware", 44.99));
        productList.add(new Product(24, "Chef Knife", "Home & Kitchen", "Cookware", 59.99));
        productList.add(new Product(25, "Cutting Board", "Home & Kitchen", "Cookware", 19.99));
        productList.add(new Product(26, "Silicone Spatula Set", "Home & Kitchen", "Cookware", 14.99));
        productList.add(new Product(27, "Scented Candle", "Home & Kitchen", "Decor", 18.50));
        productList.add(new Product(27, "Scented Candle", "Home & Kitchen", "Decor", 18.50));
        productList.add(new Product(28, "Wall Art Canvas", "Home & Kitchen", "Decor", 45.00));
        productList.add(new Product(29, "Throw Pillow", "Home & Kitchen", "Decor", 22.00));
        productList.add(new Product(30, "Ceramic Vase", "Home & Kitchen", "Decor", 32.00));
        productList.add(new Product(31, "Yoga Mat", "Sports & Outdoors", "Fitness Equipment", 25.00));
        productList.add(new Product(32, "Dumbbell Set", "Sports & Outdoors", "Fitness Equipment", 89.99));
        productList.add(new Product(33, "Resistance Bands", "Sports & Outdoors", "Fitness Equipment", 15.99));
        productList.add(new Product(34, "Jump Rope", "Sports & Outdoors", "Fitness Equipment", 12.00));
        productList.add(new Product(35, "Exercise Ball", "Sports & Outdoors", "Fitness Equipment", 29.99));
        productList.add(new Product(36, "Pull-up Bar", "Sports & Outdoors", "Fitness Equipment", 39.99));
        productList.add(new Product(37, "Camping Tent", "Sports & Outdoors", "Outdoor Gear", 150.00));
        productList.add(new Product(38, "Sleeping Bag", "Sports & Outdoors", "Outdoor Gear", 65.00));
        productList.add(new Product(39, "Hiking Backpack", "Sports & Outdoors", "Outdoor Gear", 85.00));
        productList.add(new Product(40, "Water Bottle", "Sports & Outdoors", "Outdoor Gear", 20.00));
        productList.add(new Product(41, "Mystery Novel", "Books & Stationery", "Fiction", 14.99));
        productList.add(new Product(42, "Sci-Fi Epic", "Books & Stationery", "Fiction", 18.99));
        productList.add(new Product(43, "Fantasy Adventure", "Books & Stationery", "Fiction", 16.50));
        productList.add(new Product(44, "Historical Romance", "Books & Stationery", "Fiction", 12.99));
        productList.add(new Product(45, "Thriller Book", "Books & Stationery", "Fiction", 15.00));
        productList.add(new Product(46, "Classic Literature", "Books & Stationery", "Fiction", 10.99));
        productList.add(new Product(47, "Notebook", "Books & Stationery", "Office Supplies", 6.99));
        productList.add(new Product(48, "Ballpoint Pens (Pack)", "Books & Stationery", "Office Supplies", 8.99));
        productList.add(new Product(49, "Desk Organizer", "Books & Stationery", "Office Supplies", 19.99));
        productList.add(new Product(50, "Sticky Notes", "Books & Stationery", "Office Supplies", 4.99));
        productList.add(new Product(29, "Throw Pillow", "Home & Kitchen", "Decor", 22.00));
        productList.add(new Product(30, "Ceramic Vase", "Home & Kitchen", "Decor", 32.00));
        productList.add(new Product(31, "Yoga Mat", "Sports & Outdoors", "Fitness Equipment", 25.00));
        productList.add(new Product(32, "Dumbbell Set", "Sports & Outdoors", "Fitness Equipment", 89.99));
        productList.add(new Product(33, "Resistance Bands", "Sports & Outdoors", "Fitness Equipment", 15.99));
        productList.add(new Product(34, "Jump Rope", "Sports & Outdoors", "Fitness Equipment", 12.00));
        productList.add(new Product(35, "Exercise Ball", "Sports & Outdoors", "Fitness Equipment", 29.99));
        productList.add(new Product(36, "Pull-up Bar", "Sports & Outdoors", "Fitness Equipment", 39.99));
        productList.add(new Product(37, "Camping Tent", "Sports & Outdoors", "Outdoor Gear", 150.00));
        productList.add(new Product(38, "Sleeping Bag", "Sports & Outdoors", "Outdoor Gear", 65.00));
        productList.add(new Product(39, "Hiking Backpack", "Sports & Outdoors", "Outdoor Gear", 85.00));
        productList.add(new Product(40, "Water Bottle", "Sports & Outdoors", "Outdoor Gear", 20.00));
        productList.add(new Product(41, "Mystery Novel", "Books & Stationery", "Fiction", 14.99));
        productList.add(new Product(42, "Sci-Fi Epic", "Books & Stationery", "Fiction", 18.99));
        productList.add(new Product(43, "Fantasy Adventure", "Books & Stationery", "Fiction", 16.50));
        productList.add(new Product(44, "Historical Romance", "Books & Stationery", "Fiction", 12.99));
        productList.add(new Product(45, "Thriller Book", "Books & Stationery", "Fiction", 15.00));
        productList.add(new Product(46, "Classic Literature", "Books & Stationery", "Fiction", 10.99));
        productList.add(new Product(47, "Notebook", "Books & Stationery", "Office Supplies", 6.99));
        productList.add(new Product(48, "Ballpoint Pens (Pack)", "Books & Stationery", "Office Supplies", 8.99));
        productList.add(new Product(49, "Desk Organizer", "Books & Stationery", "Office Supplies", 19.99));
        productList.add(new Product(50, "Sticky Notes", "Books & Stationery", "Office Supplies", 4.99));
    }
    public boolean addProduct(Product product){
        boolean isAdded= productList.add(product);

        return isAdded;

    }

    public Vector<Product> getProductList(){
        return productList;
    }

    public Product findProductById(int productId){
        for(Product product:productList){
            //Product product=(Product) obj; not need  for  downCaste
            if(product.id()==productId){
                return product;
            }
        }
        return null;
    }

    public Vector<Product> findProductByCategory(String category){
        Vector<Product> catogeryProduct=new Vector<>();
        for(Product product:productList){
            if(product.catotogery().equals(category)){

                catogeryProduct.add(product);
            }
        }
        return catogeryProduct;
    }

    public Vector<Product> findProductBySubCategory(String categoryName,String subCategoryName){
        Vector<Product> subCatogeryProduct=new Vector<>();
        for(Product product:productList){
            if(product.catotogery().equals(categoryName) && product.subCatogery().equals(subCategoryName)){

                subCatogeryProduct.add(product);
            }
        }
        return subCatogeryProduct;
    }




    public boolean updateProduct(int productId,double newPrice) {
        boolean isUpdated = false;

        Product existingProduct = null;
        for (Product product : productList) {
            //Product product = (Product) object;

            if (product.id() == productId) {
                existingProduct = product;

                break;
            }
        }
        if (existingProduct != null) {
            var updatedProduct = new Product(existingProduct.id(), existingProduct.name(),
                    existingProduct.catotogery(), existingProduct.subCatogery(),newPrice);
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
        for(Product product:productList){
            //Product product=(Product) object;

            if(product.id()==productId){
                existingProduct=product;

                break;
            }
        }
        if(existingProduct!=null){
            isRemoved=productList.remove(existingProduct);
        }

        return isRemoved;
    }*/




    /*private LinkedList<Product> productList = new LinkedList<>();   //LINKEDLIST

    public ProductService(){
        productList.add(new Product(1, "Wireless Earbuds", "Electronics", "Audio", 49.99));
        productList.add(new Product(2, "Bluetooth Speaker", "Electronics", "Audio", 79.99));
        productList.add(new Product(3, "Over-Ear Headphones", "Electronics", "Audio", 129.99));
        productList.add(new Product(4, "Soundbar", "Electronics", "Audio", 199.99));
        productList.add(new Product(5, "Studio Microphone", "Electronics", "Audio", 89.99));
        productList.add(new Product(6, "Wired Earphones", "Electronics", "Audio", 19.99));
        productList.add(new Product(7, "USB-C Hub", "Electronics", "Accessories", 34.99));
        productList.add(new Product(8, "Laptop Stand", "Electronics", "Accessories", 45.00));
        productList.add(new Product(9, "Wireless Mouse", "Electronics", "Accessories", 29.99));
        productList.add(new Product(10, "Mechanical Keyboard", "Electronics", "Accessories", 89.99));
        productList.add(new Product(11, "Cotton T-Shirt", "Clothing", "Men's Wear", 19.99));
        productList.add(new Product(12, "Slim Fit Jeans", "Clothing", "Men's Wear", 49.99));
        productList.add(new Product(13, "Hooded Sweatshirt", "Clothing", "Men's Wear", 39.99));
        productList.add(new Product(14, "Formal Blazer", "Clothing", "Men's Wear", 120.00));
        productList.add(new Product(15, "Cargo Shorts", "Clothing", "Men's Wear", 29.99));
        productList.add(new Product(16, "Polo Shirt", "Clothing", "Men's Wear", 25.00));
        productList.add(new Product(17, "Floral Summer Dress", "Clothing", "Women's Wear", 55.00));
        productList.add(new Product(18, "High-Waist Leggings", "Clothing", "Women's Wear", 35.00));
        productList.add(new Product(19, "Knitted Cardigan", "Clothing", "Women's Wear", 45.00));
        productList.add(new Product(20, "Denim Jacket", "Clothing", "Women's Wear", 65.00));
        productList.add(new Product(21, "Non-Stick Frying Pan", "Home & Kitchen", "Cookware", 39.99));
        productList.add(new Product(22, "Stainless Steel Pot", "Home & Kitchen", "Cookware", 49.99));
        productList.add(new Product(23, "Cast Iron Skillet", "Home & Kitchen", "Cookware", 44.99));
        productList.add(new Product(24, "Chef Knife", "Home & Kitchen", "Cookware", 59.99));
        productList.add(new Product(25, "Cutting Board", "Home & Kitchen", "Cookware", 19.99));
        productList.add(new Product(26, "Silicone Spatula Set", "Home & Kitchen", "Cookware", 14.99));
        productList.add(new Product(27, "Scented Candle", "Home & Kitchen", "Decor", 18.50));
        productList.add(new Product(27, "Scented Candle", "Home & Kitchen", "Decor", 18.50));
        productList.add(new Product(28, "Wall Art Canvas", "Home & Kitchen", "Decor", 45.00));
        productList.add(new Product(29, "Throw Pillow", "Home & Kitchen", "Decor", 22.00));
        productList.add(new Product(30, "Ceramic Vase", "Home & Kitchen", "Decor", 32.00));
        productList.add(new Product(31, "Yoga Mat", "Sports & Outdoors", "Fitness Equipment", 25.00));
        productList.add(new Product(32, "Dumbbell Set", "Sports & Outdoors", "Fitness Equipment", 89.99));
        productList.add(new Product(33, "Resistance Bands", "Sports & Outdoors", "Fitness Equipment", 15.99));
        productList.add(new Product(34, "Jump Rope", "Sports & Outdoors", "Fitness Equipment", 12.00));
        productList.add(new Product(35, "Exercise Ball", "Sports & Outdoors", "Fitness Equipment", 29.99));
        productList.add(new Product(36, "Pull-up Bar", "Sports & Outdoors", "Fitness Equipment", 39.99));
        productList.add(new Product(37, "Camping Tent", "Sports & Outdoors", "Outdoor Gear", 150.00));
        productList.add(new Product(38, "Sleeping Bag", "Sports & Outdoors", "Outdoor Gear", 65.00));
        productList.add(new Product(39, "Hiking Backpack", "Sports & Outdoors", "Outdoor Gear", 85.00));
        productList.add(new Product(40, "Water Bottle", "Sports & Outdoors", "Outdoor Gear", 20.00));
        productList.add(new Product(41, "Mystery Novel", "Books & Stationery", "Fiction", 14.99));
        productList.add(new Product(42, "Sci-Fi Epic", "Books & Stationery", "Fiction", 18.99));
        productList.add(new Product(43, "Fantasy Adventure", "Books & Stationery", "Fiction", 16.50));
        productList.add(new Product(44, "Historical Romance", "Books & Stationery", "Fiction", 12.99));
        productList.add(new Product(45, "Thriller Book", "Books & Stationery", "Fiction", 15.00));
        productList.add(new Product(46, "Classic Literature", "Books & Stationery", "Fiction", 10.99));
        productList.add(new Product(47, "Notebook", "Books & Stationery", "Office Supplies", 6.99));
        productList.add(new Product(48, "Ballpoint Pens (Pack)", "Books & Stationery", "Office Supplies", 8.99));
        productList.add(new Product(49, "Desk Organizer", "Books & Stationery", "Office Supplies", 19.99));
        productList.add(new Product(50, "Sticky Notes", "Books & Stationery", "Office Supplies", 4.99));
        productList.add(new Product(29, "Throw Pillow", "Home & Kitchen", "Decor", 22.00));
        productList.add(new Product(30, "Ceramic Vase", "Home & Kitchen", "Decor", 32.00));
        productList.add(new Product(31, "Yoga Mat", "Sports & Outdoors", "Fitness Equipment", 25.00));
        productList.add(new Product(32, "Dumbbell Set", "Sports & Outdoors", "Fitness Equipment", 89.99));
        productList.add(new Product(33, "Resistance Bands", "Sports & Outdoors", "Fitness Equipment", 15.99));
        productList.add(new Product(34, "Jump Rope", "Sports & Outdoors", "Fitness Equipment", 12.00));
        productList.add(new Product(35, "Exercise Ball", "Sports & Outdoors", "Fitness Equipment", 29.99));
        productList.add(new Product(36, "Pull-up Bar", "Sports & Outdoors", "Fitness Equipment", 39.99));
        productList.add(new Product(37, "Camping Tent", "Sports & Outdoors", "Outdoor Gear", 150.00));
        productList.add(new Product(38, "Sleeping Bag", "Sports & Outdoors", "Outdoor Gear", 65.00));
        productList.add(new Product(39, "Hiking Backpack", "Sports & Outdoors", "Outdoor Gear", 85.00));
        productList.add(new Product(40, "Water Bottle", "Sports & Outdoors", "Outdoor Gear", 20.00));
        productList.add(new Product(41, "Mystery Novel", "Books & Stationery", "Fiction", 14.99));
        productList.add(new Product(42, "Sci-Fi Epic", "Books & Stationery", "Fiction", 18.99));
        productList.add(new Product(43, "Fantasy Adventure", "Books & Stationery", "Fiction", 16.50));
        productList.add(new Product(44, "Historical Romance", "Books & Stationery", "Fiction", 12.99));
        productList.add(new Product(45, "Thriller Book", "Books & Stationery", "Fiction", 15.00));
        productList.add(new Product(46, "Classic Literature", "Books & Stationery", "Fiction", 10.99));
        productList.add(new Product(47, "Notebook", "Books & Stationery", "Office Supplies", 6.99));
        productList.add(new Product(48, "Ballpoint Pens (Pack)", "Books & Stationery", "Office Supplies", 8.99));
        productList.add(new Product(49, "Desk Organizer", "Books & Stationery", "Office Supplies", 19.99));
        productList.add(new Product(50, "Sticky Notes", "Books & Stationery", "Office Supplies", 4.99));
    }
    public boolean addProduct(Product product){
        boolean isAdded= productList.add(product);

        return isAdded;

    }

    public LinkedList<Product> getProductList(){
        return productList;
    }

    public Product findProductById(int productId){
        for(Product product:productList){
            //Product product=(Product) obj; not need  for  downCaste
            if(product.id()==productId){
                return product;
            }
        }
        return null;
    }

    public LinkedList<Product> findProductByCategory(String category){
        LinkedList<Product> catogeryProduct=new LinkedList<>();
        for(Product product:productList){
            if(product.catotogery().equals(category)){

                catogeryProduct.add(product);
            }
        }
        return catogeryProduct;
    }

    public LinkedList<Product> findProductBySubCategory(String categoryName,String subCategoryName){
        LinkedList<Product> subCatogeryProduct=new LinkedList<>();
        for(Product product:productList){
            if(product.catotogery().equals(categoryName) && product.subCatogery().equals(subCategoryName)){

                subCatogeryProduct.add(product);
            }
        }
        return subCatogeryProduct;
    }




    public boolean updateProduct(int productId,double newPrice) {
        boolean isUpdated = false;

        Product existingProduct = null;
        for (Product product : productList) {
            //Product product = (Product) object;

            if (product.id() == productId) {
                existingProduct = product;

                break;
            }
        }
        if (existingProduct != null) {
            var updatedProduct = new Product(existingProduct.id(), existingProduct.name(),
                    existingProduct.catotogery(), existingProduct.subCatogery(),newPrice);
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
        for(Product product:productList){
            //Product product=(Product) object;

            if(product.id()==productId){
                existingProduct=product;

                break;
            }
        }
        if(existingProduct!=null){
            isRemoved=productList.remove(existingProduct);
        }

        return isRemoved;
    }*/


    //this is ArrayList Collection
    /* private ArrayList<Product> productList = new LinkedList<>();   //LINKEDLIST

    public ProductService(){
        productList.add(new Product(1, "Wireless Earbuds", "Electronics", "Audio", 49.99));
        productList.add(new Product(2, "Bluetooth Speaker", "Electronics", "Audio", 79.99));
        productList.add(new Product(3, "Over-Ear Headphones", "Electronics", "Audio", 129.99));
        productList.add(new Product(4, "Soundbar", "Electronics", "Audio", 199.99));
        productList.add(new Product(5, "Studio Microphone", "Electronics", "Audio", 89.99));
        productList.add(new Product(6, "Wired Earphones", "Electronics", "Audio", 19.99));
        productList.add(new Product(7, "USB-C Hub", "Electronics", "Accessories", 34.99));
        productList.add(new Product(8, "Laptop Stand", "Electronics", "Accessories", 45.00));
        productList.add(new Product(9, "Wireless Mouse", "Electronics", "Accessories", 29.99));
        productList.add(new Product(10, "Mechanical Keyboard", "Electronics", "Accessories", 89.99));
        productList.add(new Product(11, "Cotton T-Shirt", "Clothing", "Men's Wear", 19.99));
        productList.add(new Product(12, "Slim Fit Jeans", "Clothing", "Men's Wear", 49.99));
        productList.add(new Product(13, "Hooded Sweatshirt", "Clothing", "Men's Wear", 39.99));
        productList.add(new Product(14, "Formal Blazer", "Clothing", "Men's Wear", 120.00));
        productList.add(new Product(15, "Cargo Shorts", "Clothing", "Men's Wear", 29.99));
        productList.add(new Product(16, "Polo Shirt", "Clothing", "Men's Wear", 25.00));
        productList.add(new Product(17, "Floral Summer Dress", "Clothing", "Women's Wear", 55.00));
        productList.add(new Product(18, "High-Waist Leggings", "Clothing", "Women's Wear", 35.00));
        productList.add(new Product(19, "Knitted Cardigan", "Clothing", "Women's Wear", 45.00));
        productList.add(new Product(20, "Denim Jacket", "Clothing", "Women's Wear", 65.00));
        productList.add(new Product(21, "Non-Stick Frying Pan", "Home & Kitchen", "Cookware", 39.99));
        productList.add(new Product(22, "Stainless Steel Pot", "Home & Kitchen", "Cookware", 49.99));
        productList.add(new Product(23, "Cast Iron Skillet", "Home & Kitchen", "Cookware", 44.99));
        productList.add(new Product(24, "Chef Knife", "Home & Kitchen", "Cookware", 59.99));
        productList.add(new Product(25, "Cutting Board", "Home & Kitchen", "Cookware", 19.99));
        productList.add(new Product(26, "Silicone Spatula Set", "Home & Kitchen", "Cookware", 14.99));
        productList.add(new Product(27, "Scented Candle", "Home & Kitchen", "Decor", 18.50));
        productList.add(new Product(27, "Scented Candle", "Home & Kitchen", "Decor", 18.50));
        productList.add(new Product(28, "Wall Art Canvas", "Home & Kitchen", "Decor", 45.00));
        productList.add(new Product(29, "Throw Pillow", "Home & Kitchen", "Decor", 22.00));
        productList.add(new Product(30, "Ceramic Vase", "Home & Kitchen", "Decor", 32.00));
        productList.add(new Product(31, "Yoga Mat", "Sports & Outdoors", "Fitness Equipment", 25.00));
        productList.add(new Product(32, "Dumbbell Set", "Sports & Outdoors", "Fitness Equipment", 89.99));
        productList.add(new Product(33, "Resistance Bands", "Sports & Outdoors", "Fitness Equipment", 15.99));
        productList.add(new Product(34, "Jump Rope", "Sports & Outdoors", "Fitness Equipment", 12.00));
        productList.add(new Product(35, "Exercise Ball", "Sports & Outdoors", "Fitness Equipment", 29.99));
        productList.add(new Product(36, "Pull-up Bar", "Sports & Outdoors", "Fitness Equipment", 39.99));
        productList.add(new Product(37, "Camping Tent", "Sports & Outdoors", "Outdoor Gear", 150.00));
        productList.add(new Product(38, "Sleeping Bag", "Sports & Outdoors", "Outdoor Gear", 65.00));
        productList.add(new Product(39, "Hiking Backpack", "Sports & Outdoors", "Outdoor Gear", 85.00));
        productList.add(new Product(40, "Water Bottle", "Sports & Outdoors", "Outdoor Gear", 20.00));
        productList.add(new Product(41, "Mystery Novel", "Books & Stationery", "Fiction", 14.99));
        productList.add(new Product(42, "Sci-Fi Epic", "Books & Stationery", "Fiction", 18.99));
        productList.add(new Product(43, "Fantasy Adventure", "Books & Stationery", "Fiction", 16.50));
        productList.add(new Product(44, "Historical Romance", "Books & Stationery", "Fiction", 12.99));
        productList.add(new Product(45, "Thriller Book", "Books & Stationery", "Fiction", 15.00));
        productList.add(new Product(46, "Classic Literature", "Books & Stationery", "Fiction", 10.99));
        productList.add(new Product(47, "Notebook", "Books & Stationery", "Office Supplies", 6.99));
        productList.add(new Product(48, "Ballpoint Pens (Pack)", "Books & Stationery", "Office Supplies", 8.99));
        productList.add(new Product(49, "Desk Organizer", "Books & Stationery", "Office Supplies", 19.99));
        productList.add(new Product(50, "Sticky Notes", "Books & Stationery", "Office Supplies", 4.99));
        productList.add(new Product(29, "Throw Pillow", "Home & Kitchen", "Decor", 22.00));
        productList.add(new Product(30, "Ceramic Vase", "Home & Kitchen", "Decor", 32.00));
        productList.add(new Product(31, "Yoga Mat", "Sports & Outdoors", "Fitness Equipment", 25.00));
        productList.add(new Product(32, "Dumbbell Set", "Sports & Outdoors", "Fitness Equipment", 89.99));
        productList.add(new Product(33, "Resistance Bands", "Sports & Outdoors", "Fitness Equipment", 15.99));
        productList.add(new Product(34, "Jump Rope", "Sports & Outdoors", "Fitness Equipment", 12.00));
        productList.add(new Product(35, "Exercise Ball", "Sports & Outdoors", "Fitness Equipment", 29.99));
        productList.add(new Product(36, "Pull-up Bar", "Sports & Outdoors", "Fitness Equipment", 39.99));
        productList.add(new Product(37, "Camping Tent", "Sports & Outdoors", "Outdoor Gear", 150.00));
        productList.add(new Product(38, "Sleeping Bag", "Sports & Outdoors", "Outdoor Gear", 65.00));
        productList.add(new Product(39, "Hiking Backpack", "Sports & Outdoors", "Outdoor Gear", 85.00));
        productList.add(new Product(40, "Water Bottle", "Sports & Outdoors", "Outdoor Gear", 20.00));
        productList.add(new Product(41, "Mystery Novel", "Books & Stationery", "Fiction", 14.99));
        productList.add(new Product(42, "Sci-Fi Epic", "Books & Stationery", "Fiction", 18.99));
        productList.add(new Product(43, "Fantasy Adventure", "Books & Stationery", "Fiction", 16.50));
        productList.add(new Product(44, "Historical Romance", "Books & Stationery", "Fiction", 12.99));
        productList.add(new Product(45, "Thriller Book", "Books & Stationery", "Fiction", 15.00));
        productList.add(new Product(46, "Classic Literature", "Books & Stationery", "Fiction", 10.99));
        productList.add(new Product(47, "Notebook", "Books & Stationery", "Office Supplies", 6.99));
        productList.add(new Product(48, "Ballpoint Pens (Pack)", "Books & Stationery", "Office Supplies", 8.99));
        productList.add(new Product(49, "Desk Organizer", "Books & Stationery", "Office Supplies", 19.99));
        productList.add(new Product(50, "Sticky Notes", "Books & Stationery", "Office Supplies", 4.99));
    }
    public boolean addProduct(Product product){
        boolean isAdded= productList.add(product);

        return isAdded;

    }

    public ArrayList<Product> getProductList(){
        return productList;
    }

    public Product findProductById(int productId){
        for(Product product:productList){
            //Product product=(Product) obj; not need  for  downCaste
            if(product.id()==productId){
                return product;
            }
        }
        return null;
    }

    public ArrayList<Product> findProductByCategory(String category){
        ArrayList<Product> catogeryProduct=new ArrayList<>();
        for(Product product:productList){
            if(product.catotogery().equals(category)){

                catogeryProduct.add(product);
            }
        }
        return catogeryProduct;
    }

    public ArrayList<Product> findProductBySubCategory(String categoryName,String subCategoryName){
        ArrayList<Product> subCatogeryProduct=new ArrayList<>();
        for(Product product:productList){
            if(product.catotogery().equals(categoryName) && product.subCatogery().equals(subCategoryName)){

                subCatogeryProduct.add(product);
            }
        }
        return subCatogeryProduct;
    }




    public boolean updateProduct(int productId,double newPrice) {
        boolean isUpdated = false;

        Product existingProduct = null;
        for (Product product : productList) {
            //Product product = (Product) object;

            if (product.id() == productId) {
                existingProduct = product;

                break;
            }
        }
        if (existingProduct != null) {
            var updatedProduct = new Product(existingProduct.id(), existingProduct.name(),
                    existingProduct.catotogery(), existingProduct.subCatogery(),newPrice);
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
        for(Product product:productList){
            //Product product=(Product) object;

            if(product.id()==productId){
                existingProduct=product;

                break;
            }
        }
        if(existingProduct!=null){
            isRemoved=productList.remove(existingProduct);
        }

        return isRemoved;
    }*/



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
