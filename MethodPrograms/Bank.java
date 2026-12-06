import java.util.*;
class Bank
{
	static float balance=10000;
	String withdraw(float money)
	{
		if(money>balance)
		{
			 return  "Insufficient balance";
		}
		balance-=money;
		return "money is withdrawed";

	}
	String deposit(float money)
	{
		balance+=money;
		return "cash is deposited";
	}
	float checkBalance()
	{
		return balance;
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		Bank b=new Bank();
		System.out.println("enter 1 for withdrawel, 2 for deposit, 3 for check balance, 0 for exit");
		int option=sc.nextInt();
		while(option!=0)
		{	 
			switch(option)
			{	
				case 1:
					{
					System.out.println("enter the money to withdrawel");
					int money=sc.nextInt();
					System.out.println(b.withdraw(money));
					break;
					}
				case 2:
					{
					System.out.println("enter the money to deposit");
					int money=sc.nextInt();
					System.out.println(b.deposit(money));
					break;
					}
				case 3:
					{
					System.out.println("Balance is "+balance);
					break;
					}
				default:
					{
					System.out.println("invalid input");
					break;
					}
		
			} 
			System.out.println("enter option");
			option=sc.nextInt();
			
		}
	}
					
					
		
	
	
	
		
	
	
}