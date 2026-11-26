package com.codegnan.app.javaapp35.entity;

import java.io.Serializable;
import java.time.LocalDate;

public record Product(int id , String name , double price , LocalDate dateOfManufacture , LocalDate dateOfExpiry) implements Serializable {
}
