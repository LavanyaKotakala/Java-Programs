import java.util.*;
class Students
{	int id;
	String name;
	long mobile_number;
	double percentage;
	Students(int id,String name ,long mobile_number, double percentage)
	{
	this.id=id;
	this.name=name;
	this.mobile_number=mobile_number;
	this.percentage=percentage;
	}
	void displayDetails()
	{
		System.out.println(id+"\n"+name+"\n"+mobile_number+"\n"+percentage);
	}
	public static void main(String args[])
	{
		Students s1=new Students(1,"Lavanya",1987654321l,89.5);
		s1.displayDetails();
		Students s2=new Students(2,"Laxman",876543210l,95);
		s2.displayDetails();
		Students s3=new Students(3,"supriya",5432167890l,90);
		s3.displayDetails();
	}
}
		
