import java.util.Scanner;
class Book{
	int bookid;
	String title;
	String author;
	int op;
	boolean status;
	void getData(int id,String t,String a)
	{
		bookid=id;
		title=t;
		author=a;
		status=true;
	}
	void issueBook()
	{
		if(status==true)
		{
			status=false;
			System.out.println("Book issued successfully");
		}
		else
		{
			System.out.println("Book already issued");
		}
	}
	void returnBook()
	{
		if(status==false)
		{
			status=true;
			System.out.println("Book returned successfully");
		}
	}
	void display()
	{
		System.out.println("Book_id="+bookid);
		System.out.println("Book Name="+title);
		System.out.println("Author Name="+author);
		if(status==true)
		{
			System.out.println("Book Available");
		}
		else
		{
			System.out.println("Book is not available");
		}
	}
	public static void main(String[] args)
	{
		Book b=new Book();
		Scanner sc=new Scanner(System.in);
		try{
			System.out.print("Enter the Bookid:");
			int bookid=sc.nextInt();
			sc.nextLine();
			System.out.print("Enter the Book Name:");
			String title=sc.nextLine();
			System.out.print("Enter the Author Name:");
			String author=sc.nextLine();
			b.getData(bookid,title,author);
			int op;
			do{
				System.out.print("\n\nChoose operation to perform(1=issue,2=return,3=Display,4=Exit):");
				op=sc.nextInt();
				sc.nextLine();
				switch(op)
				{
					case 1:
						System.out.print("Enter the title of the book:");
						title=sc.nextLine();
						b.issueBook();
						break;
					case 2:
						System.out.print("Enter the title of the book:");
						title=sc.nextLine();
						b.returnBook();
						break;
					case 3:
						b.display();
						break;
					case 4:
						System.out.println("Exit");
						break;
				        default:
						System.out.println("Invalid operation");
						break;
				}
			}
			while(op!=4);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
