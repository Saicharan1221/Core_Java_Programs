package com.codegnan.javaStudentAppllication.program;

import com.codegnan.javaStudentAppllication.entity.StudentData;
import com.codegnan.javaStudentAppllication.service.StudentOperationService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args) {
        StudentOperationService studentOperationService = new StudentOperationService();
        ArrayList<StudentData> studentData = studentOperationService.getStudentInfo();
        for (StudentData obj : studentData) {
            out.println(obj);
        }

        out.println();
        out.println(studentOperationService.findStudentInfomationById(1));

        out.println();
        out.println("=================================================================================");
        HashMap<Integer, StudentData> studentHashMap = studentOperationService.getStudentInfoHashMap();
        ArrayList<StudentData> newArralyList= new ArrayList<>(studentHashMap.values());
        for(StudentData stuData : newArralyList){
            out.println(stuData);
        }
        out.println();
        out.println("=================================================================================");
       // out.print(studentHashMap);
        out.println();

        HashSet<String> studentCourse = new HashSet<>();
        studentData.forEach(stuCourse -> {
            studentCourse.add(stuCourse.courseName());
        });
       /*for(StudentData stuCourse : studentData){
           studentCourse.add(stuCourse.courseName());

          // out.println(studentCourse);
       }*/
       out.println("Student Unique Course :");
       out.println(studentCourse);
       out.println("Count of Student Unique Course : "+studentCourse.size());





    }

}
