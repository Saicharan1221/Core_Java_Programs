package com.codegnan.app.javaapp37.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import static java.lang.System.out;

public class EmployeeServiceImp implements  EmployeeService {
    //Character stream
    public ArrayList readFile(File file) {
        ArrayList fileContentsList = new ArrayList();


        // File file = new File(file);

        try (FileReader fr=new FileReader(file)) {
            //byte[] data = fr.readAllBytes();
            char[] data= new char[1024];


            fr.read(data);
            for(int i=0;i<data.length;i++){
                out.println(data[i]+" = "+(int)data[i]);

            }

            out.println("character "+data);
            String fileContent = new String(data);

            String[] fileContentsArr = fileContent.split(",");

            int data1=Integer.parseInt(fileContentsArr[0]);
            fileContentsList.add(data1);

            String data2=fileContentsArr[1].trim();
            fileContentsList.add(data2);

            if(fileContentsArr.length>=3){
                String data3=fileContentsArr[2].trim();
                fileContentsList.add(data3);
            }

            if(fileContentsArr.length>=4){
                Long data4=Long.parseLong(fileContentsArr[3]);
                fileContentsList.add(data4);
            }

            if(fileContentsArr.length>=5){
                LocalDate data5=LocalDate.parse(fileContentsArr[4].trim());
                fileContentsList.add(data5);
            }


        } catch (IOException ioException) {
            ioException.printStackTrace();
        }

        return fileContentsList;
    }


    // Byte Stream function
    /*public ArrayList readFile(File file) {
        ArrayList fileContentsList = new ArrayList();


        // File file = new File(file);

        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] data = fis.readAllBytes();
            String fileContent = new String(data);

            String[] fileContentsArr = fileContent.split(",");

            int data1=Integer.parseInt(fileContentsArr[0]);
            fileContentsList.add(data1);

            String data2=fileContentsArr[1];
            fileContentsList.add(data2);

            if(fileContentsArr.length>=3){
                String data3=fileContentsArr[2];
                fileContentsList.add(data3);
            }

            if(fileContentsArr.length>=4){
                Long data4=Long.parseLong(fileContentsArr[3]);
                fileContentsList.add(data4);
            }

            if(fileContentsArr.length>=5){
                LocalDate data5=LocalDate.parse(fileContentsArr[4]);
                fileContentsList.add(data5);
            }


        } catch (IOException ioException) {
            ioException.printStackTrace();
        }

        return fileContentsList;
    }*/

    /*public String readFile(File file) {
        String fileContent = null;

       // File file = new File(file);

        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] data = fis.readAllBytes();
            fileContent = new String(data);


        } catch (IOException ioException) {
            ioException.printStackTrace();
        }

        return fileContent;
    }*/
}
