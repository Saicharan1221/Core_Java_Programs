import java.util.Scanner;
class Program2{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);

System.out.print("Enter a : ");
int a=sc.nextInt();

System.out.print("Enter b : ");
int b=sc.nextInt();

System.out.println();
System.out.println("addition : "+(a+b));
System.out.println("subraction : "+(a-b));
System.out.println("division : "+(a/b));
System.out.println("multiplication : "+(a*b));
}
}