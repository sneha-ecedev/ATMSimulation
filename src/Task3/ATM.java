package Task3;
import java.util.Scanner;
public class ATM {

	 int Amount = 1000;
	 void checkbalance(){
		System.out.println("Main Balance:"+Amount);	
		}
	 void DepositAmount(int depositAmount) {
		 Amount = Amount+depositAmount;
		 System.out.println("Balance Amount:"+Amount);
		 System.out.println("Successfully Added");
	 }
	 void withdrawAmount(int withdrawAmount) {
		 if(Amount>=withdrawAmount) {
			 Amount =Amount-withdrawAmount;
			 System.out.println("Balance Amount:"+Amount);
		 }else {
			 System.out.println("Insufficient balance");
		 }
	 }

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		ATM cash = new ATM();
		char choice;
		
		System.out.println("============================");
		System.out.println("       Simple ATM           ");
		System.out.println("============================");
		do {
		System.out.println("----------------------------");
		System.out.println("Enter 1 check Balance");
		System.out.println("Enter 2 Deposit Amount");
		System.out.println("Enter 3 withdraw Amount");
		System.out.println("Enter 4 Exit");
	
		int num = sc.nextInt();
		switch(num) {
		case 1:{
			cash.checkbalance();
		}
		break;
		case 2:{
			System.out.println("Enter The Deposit Amount:");
			int depositAmount =sc.nextInt();
			cash.DepositAmount(depositAmount);
		}
		break;
		case 3:{
		   System.out.println("Enter the withdraw Amount:");
		   int withdrawAmount = sc.nextInt();
		   cash.withdrawAmount(withdrawAmount);
		}
		break;
		case 4:{
			System.out.println("Thank you for using the ATM");
		return;
		}
		}
	     System.out.println("You want continue to using the atm:Y/N");
		 choice = sc.next().charAt(0);
		}while(choice == 'Y'|| choice =='y');
	
		sc.close();
	
	}
}
