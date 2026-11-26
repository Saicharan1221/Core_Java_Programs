package com.codegnan.app.hosipatalManagementsystem.service;

import com.codegnan.app.hosipatalManagementsystem.appiontment.Appionttment;
import com.codegnan.app.hosipatalManagementsystem.interfaces.Bonus;
import com.codegnan.app.hosipatalManagementsystem.interfaces.Payable;
import com.codegnan.app.hosipatalManagementsystem.parentClass.Person;

import static java.lang.System.out;

public class Doctor extends Person  implements Payable, Bonus {
 public void treatPatients(String satus){

     if(satus.equals(Appionttment.BOOKED)){
         out.println("Give Treatment to the Patient");
     }else if(satus.equals((Appionttment.CANCLED))){
         out.println("Before Treatment Make A Appointment");
     }else{
         out.println("Thank You for Conculting ");
     }

 }
 public void prescrideMedicine(){
     out.println(" Percriding the medicine for patient ");
 }
 @Override
 public double calcluateSalary(double salary){
     return salary;
 }

 @Override
 public double calculateBonus(double salary,double salbonus){
     return (salary/salbonus)*100;
 }


}
