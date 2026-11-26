import java.util.Scanner;
import java.util.*;
class Program3{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);

System.out.print("Enter a : ");
int a=sc.nextInt();

System.out.print("Enter b : ");
int b=sc.nextInt();

System.out.print("Enter operation : ");
String oper=sc.next();



//int OperationType=sc.nextInt();


int result=0;

if(oper.equals("add")) {
 result=a+b;
}else if(oper.equals("sub")) {
result=a-b;
}else if(oper.equals("div")) {
result=a/b;
}else if(oper.equals("mul")) {
result=a*b;
}
System.out.println("result : "+result);
}
}