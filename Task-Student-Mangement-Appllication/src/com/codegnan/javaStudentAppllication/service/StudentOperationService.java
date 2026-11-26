package com.codegnan.javaStudentAppllication.service;

import com.codegnan.javaStudentAppllication.entity.StudentData;

import javax.print.attribute.IntegerSyntax;
import java.util.ArrayList;
import java.util.HashMap;

public class StudentOperationService {
    private ArrayList<StudentData> studentList = new ArrayList<>();
    private HashMap<Integer,StudentData> studentMao=new HashMap<>();

    public StudentOperationService(){

        StudentData studentData1 = new StudentData(1, "SaiCharan", "saiCharan@gmail.com", "CSE",100.0);
        studentList.add(studentData1);
        studentMao.put(studentData1.id(),studentData1);

        studentData1 = new StudentData(2, "Sai", "sai@gmail.com", "CSE-DS",98.0);
        studentList.add(studentData1);
        studentMao.put(studentData1.id(),studentData1);

        // studentList.add(new StudentData(2, "Sai", "sai@gmail.com", "CSE-DS",98.0));
        studentData1 = new StudentData(3,"charan","charan@gmail.com","AI",95.0);
        studentList.add(studentData1);
        studentMao.put(studentData1.id(),studentData1);

        studentData1 = new StudentData(4,"charansai","charansai@gmail.com","AI",92.0);
        studentList.add(studentData1);
        studentMao.put(studentData1.id(),studentData1);

        studentData1 = new StudentData(5,"Boggula","boggula@gmail.com","CSE",82.0);
        studentList.add(studentData1);
        studentMao.put(studentData1.id(),studentData1);
      //  studentMao.put(1,new StudentData())


    }

    public ArrayList<StudentData> getStudentInfo(){
        return studentList;
    }
    public HashMap<Integer, StudentData> getStudentInfoHashMap() {
        return studentMao;
    }


    public StudentData  findStudentInfomationById(int stuId){

        for(StudentData studentData : studentList){
            if(studentData.id()==stuId){
                return studentData;
            }
        }
        return null;

    }






}
