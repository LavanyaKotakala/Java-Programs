class Constructor
{
	Constructor(int a)
	{
		System.out.pritnln(a);
	}
	Constructor(Constructor obj ,String s)
	{
		System.out.println(s);
	}
	Constructor(Constructor obj,float f)
	{
		System.out.println(f);	
	}
}
class Main
{
	public static void main(String args[])
	{
		new Constructor(new Constructor(10),"hello");	
	}
}
