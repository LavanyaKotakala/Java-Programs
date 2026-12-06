import java.util.Scanner;
class A
{
	static void print(int a , int b)
	{
		int temp=0;
		for(int i=a;i<=b;i++)
		{
			if(i%2==0)
			{	if(temp==0)
				{
					System.out.println(i);
					temp++;
				}
				else
				{
					temp--;
				}
			}
		}
	}
	public static void main(String[] args)
	{	Scanner sc=new Scanner(System.in);
		print(sc.nextInt(),sc.nextInt());
	}
}
		

	