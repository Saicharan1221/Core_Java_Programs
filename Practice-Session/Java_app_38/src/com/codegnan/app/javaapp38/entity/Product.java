package com.codegnan.app.javaapp38.entity;

import java.time.LocalDate;

public record Product(int id , String name , double price , LocalDate dataOfMagmifacture , LocalDate expiryDate) {


}
