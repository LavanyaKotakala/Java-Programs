import java.util.*;
class Bank
{	String name;
	int pin;
	String address;
	long phone_number;
	static String branch_name="hyderabad";
	static String IFSC_code="hyd12345";
	static float balance=10000;
	Bank(String name,int pin,String address,long phone_number)
	{
		this.name=name;
		this.pin=pin;
		this.address=address;
		this.phone_number=phone_number;
	}
	void accountDetails()
	{
		System.out.println(name);
		System.out.println(phone_number);
		System.out.println(balance);
		System.out.println(pin);
		System.out.println(address);
	}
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
		Bank b=new Bank(s.next(),sc.nextInt(),sc.next(),sc.nextLong());
		b.accountDetails();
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