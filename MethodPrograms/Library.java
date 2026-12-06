import java.util.*;
class Library
{	static Scanner sc=new Scanner(System.in);
	static Library l=new Library();
	int books;
	String issueBook(int n)
	{	if(n<=l.books)
		{	books-=n;
			return "Books issued successfully";
		}
		return "requested boooks are not available";
		
	}
	String returnBook(int n)
	{	l.books+=n;
		return "books returned successfully";
		
	}
	int availableBook()
	{	
		return l.books;
	}
	public static void main(String args[])
	{	System.out.println("enter initial no.of books");
		l.books=sc.nextInt();
		System.out.println("enter books to issue");
		int a=sc.nextInt();
		System.out.println("enter books to return");
		int returnedBooks=sc.nextInt();
		System.out.println(l.issueBook(a));
		System.out.println(l.returnBook(returnedBooks));
		System.out.println("Available Books :"+l.books);
		
		

			
	}
	
}