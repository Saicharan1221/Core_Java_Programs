package com.codegnan.app.javaapp35.service;

import com.codegnan.app.javaapp35.entity.Product;

import java.io.*;
import java.time.LocalDate;

public class ProductService {
    private File file =new  File("C:\\company-data\\Product-data.txt");

   // COPYPASTE METHOD
    public boolean copyPaste(String fileToRead, String fileToWrite) {
        boolean isCopied = false;

        File fileToReadFrom = new File(fileToRead);
        File fileToWriteTo = new File(fileToWrite);

        // TRY-WITH-RESOURCES
        try (FileInputStream fis = new FileInputStream(fileToReadFrom);
             FileOutputStream fos = new FileOutputStream(fileToWriteTo)) {

            byte[] data = fis.readAllBytes();
            fos.write(data);

            isCopied = true;
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }

        return isCopied;
    }

    /*public boolean copyPaste(String fileToRead, String fileToWrite) {
        boolean isCopied = false;

        File fileToReadFrom = new File(fileToRead);
        File fileToWriteTo = new File(fileToWrite);

        FileInputStream fis = null;
        FileOutputStream fos = null;

        try {
            fis = new FileInputStream(fileToReadFrom);
            fos = new FileOutputStream(fileToWriteTo);

            byte[] data = fis.readAllBytes();
            fos.write(data);

            isCopied = true;
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fos != null) {
                    fos.close();
                }

                if (fis != null) {
                    fis.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return isCopied;
    }*/

    public String readFile(String fileToRead) {
        String fileContent = "";

        File file = new File(fileToRead);

        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] data = fis.readAllBytes();
            fileContent = new String(data);

            // BYTE-BY-BYTE READING
            /*int ascii = 0;
            do {
                ascii = fis.read();

                if (ascii != -1) {
                    char ch = (char) ascii;
                    fileContent += ch;
                }
            } while (ascii != -1);*/
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }

        return fileContent;
    }

    public String readFile2(String fileToRead) {
        String fileContent = "";

        FileReader fr = null;

        try {
            File file = new File(fileToRead);
            fr = new FileReader(file);

            char[] data = new char[10000];
            fr.read(data);
            fileContent = new String(data);

            // CHARACTER-BY-CHARACTER READING
            /*int ascii = 0;
            do {
                ascii = fr.read();

                if (ascii != -1) {
                    char ch = (char) ascii;
                    fileContent += ch;
                }
            } while (ascii != -1);*/
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return fileContent;
    }

    public boolean addProduct(Product product) {
        boolean isAdded = false;

        int productId = product.id();
        String name = product.name();
        double productPrice= product.price();
        LocalDate productDateOfManufacture = product.dateOfManufacture();
        LocalDate productDateOfExpiry=product.dateOfExpiry();
        String employeeData = productId + "@" + name + "@" + productPrice +"@"+productDateOfManufacture + "@"+ productDateOfExpiry + "\n";
        byte[] data = employeeData.getBytes();

        FileOutputStream fos = null;

        try {
            fos = new FileOutputStream(file);

            fos.write(data);

            isAdded = true;
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fos != null) {
                    fos.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return isAdded;
    }

    public boolean addProduct2(Product product) {
        boolean isAdded = false;

        int productId = product.id();
        String name = product.name();
        double productPrice= product.price();
        LocalDate productDateOfManufacture = product.dateOfManufacture();
        LocalDate productDateOfExpiry=product.dateOfExpiry();
        String employeeData = productId + "@" + name + "@" + productPrice +"@"+productDateOfManufacture + "@"+ productDateOfExpiry + "\n";
        byte[] data = employeeData.getBytes();

        FileOutputStream fos = null;

        try {
            fos = new FileOutputStream(file);

            fos.write(data);

            isAdded = true;
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fos != null) {
                    fos.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return isAdded;
    }


    public boolean addProduct3(Product product) {
        boolean isAdded = false;

        int productId = product.id();
        String name = product.name();
        double productPrice= product.price();
        LocalDate productDateOfManufacture = product.dateOfManufacture();
        LocalDate productDateOfExpiry=product.dateOfExpiry();
        String employeeData = productId + "@" + name + "@" + productPrice +"@"+productDateOfManufacture + "@"+ productDateOfExpiry + "\n";
        byte[] data = employeeData.getBytes();

        FileOutputStream fos = null;

        try {
            fos = new FileOutputStream(file);

            fos.write(data);

            isAdded = true;
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fos != null) {
                    fos.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return isAdded;
    }


    public Product readProduct() {
        Product product = null;

        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try {
            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);

            product = (Product) ois.readObject();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } catch (ClassNotFoundException classNotFoundException) {
            classNotFoundException.printStackTrace();
        } finally {
            try {
                if (ois != null) {
                    ois.close();
                }

                if (fis != null) {
                    fis.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return product;
    }

    public Product findProductById(int employeeId) {
        Product product = null;

        FileInputStream fis = null;

        try {
            fis = new FileInputStream(file);

            byte[] contents = new byte[fis.available()];
            fis.read(contents);

            String textContext = new String(contents);
            String[] data = textContext.split("@");

            int proId= Integer.parseInt(data[0]);
            String name = data[1];
            double proPrice=Double.parseDouble(data[2]);
            LocalDate dateOfManufacture=LocalDate.parse(data[3]);;
            LocalDate dateOfExpiry = LocalDate.parse(data[4]);


            product = new Product(proId, name, proPrice,dateOfManufacture,dateOfExpiry);
        } catch (IOException ioException) {
            ioException.printStackTrace();
        } finally {
            try {
                if (fis != null) {
                    fis.close();
                }
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }

        return product;
    }
}
