import java.util.*;
class Calculate
{
	int calculate(int a,int b)
	{
		return 0;
	}
	
}
class Add extends Calculate
{
	int calculate(int a, int b)
	{
	return a+b;
	} 
	
}
class Multiplication extends Calculate
{
	int calculate(int a,int b)
	{
		return a*b;
	}
}
class Main
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter 1 for addition 2 for multiplication");
		int choice=sc.nextInt();
		switch(choice)
		{
			case 1:
				int a=sc.nextInt();
				int b=sc.nextInt();
				System.out.println("Addition is :"+new Add().calculate(a,b));
				break;
			case 2:
				int c=sc.nextInt();
				int d=sc.nextInt();
				System.out.println("Multiplication is :"+new Multiplication().calculate(c,d));
				break;
			default:
				System.out.println("invalid input");
		}
	}
}
