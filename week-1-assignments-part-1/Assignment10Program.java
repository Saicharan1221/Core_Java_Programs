import static java.lang.System.out;
import java.util.Scanner;

class Assignment10Program{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
                int balance=5000;
		int n=0;
		while(n!=4) {
                out.println(""" 
		  	Enter 1, Check balance,
			Enter 2, Deposit money,
			Enter 3, Withdraw money,
			Enter 4, Exit, """);
                
		out.print("Enter a Number : ");
		 n=sc.nextInt();
		if(n==1) {
			out.println("balance in your Account : "+balance);
		}else if(n==2) {
                      out.print("Enter Amount for Deposite : ");     
		      int amount=sc.nextInt();
			if(amount>0) {
				balance=balance+amount;
				 out.print("balance in your Account :"+balance); 
			}else {
				out.print("Enter a positive deposit amount:"); 
			}
		}else if(n==3) {
                     out.print("Enter Amount for Withdraw : ");
                    int amount=sc.nextInt();
			if(amount>0 && amount<=balance) {
				balance=balance-amount;
				out.print("balance in your Account :"+balance); 
			}else {
				out.print("Insufficient amount."); 
			}
		}else if(n==4) {
			out.print("Exit, ThankYou ");
		}else {
			out.print("Invalid");
		}
		}

	}
			
}
