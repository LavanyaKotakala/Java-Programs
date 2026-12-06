import java.util.*;
class Student
{
	String s_name;
	int s_id;
	double s_marks;
	long s_ph_number;
	Student(String name, int id,double marks ,long mobileNumber)
	{
		s_name=name;
		s_id=id;
		s_marks=marks;
		s_ph_number=mobileNumber;
		
	}
	void display()
	{
		System.out.println(s_name);
		System.out.println(s_id);
		System.out.println(s_marks);
		System.out.println(s_ph_number);
	}
	public static void main(String[] args)
	{
	Scanner sc=new Scanner(System.in);
	Student s1=new Student(sc.next(),sc.nextInt(),sc.nextDouble(),sc.nextLong());
	s1.display(); 
	Student s2=new Student(sc.next(),sc.nextInt(),sc.nextDouble(),sc.nextLong());
	s2.display(); 
	}
}

		