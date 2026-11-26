import java.util.Scanner;
class Program1{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter Your name: ");
String name=sc.nextLine();
System.out.print("Enter your age: ");
int age=sc.nextInt();
System.out.println();
System.out.println("your name is: "+name);
System.out.println("your age is: "+age);
}
}