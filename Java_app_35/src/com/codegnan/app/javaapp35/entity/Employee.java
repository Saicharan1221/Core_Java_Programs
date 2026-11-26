package com.codegnan.app.javaapp35.entity;
import java.io.Serializable; // MARKER INTERFACE
import java.time.LocalDate;

public record Employee(int id , String name,LocalDate dateOfJoining)  implements Serializable {
}
