import java.util.Scanner;
class B
{	int add(int a,int b)
	{
		return (a+b);
	}
	public static void main(String args[])
	{	B obj=new B();
		Scanner sc=new Scanner(System.in);
		int c=obj.add(sc.nextInt(),sc.nextInt());
		if((c&1)==0)
			System.out.println("even");
		else
			System.out.println("odd");
	}	
}