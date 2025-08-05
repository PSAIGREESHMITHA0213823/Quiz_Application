import java.util.InputMismatchException;
import java.util.Scanner;
public class Collect_Details_Of_Player extends Questions{
	static String Name;
	static int Age;
	static String Education;
	static String City;
	void CollectData()
	{
		try {
	System.out.println("*******************************");
	System.out.println("Welcome");
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Your Name:");
	Name=sc.nextLine();
	System.out.println("Enter Your Age:");
	Age=sc.nextInt();
	System.out.println("Enter Education Qualification");
	Education=sc.next();
	System.out.println("Enter Your City:");
	City=sc.next();
	System.out.println("*******************************");
		}
	catch(NegativeArraySizeException ne)
		{
		System.out.println("Wrong age");
		}
	catch(InputMismatchException ie)
		{
		System.out.println("Wrong Input");
		}
		catch(NullPointerException np)
		{
		System.out.println("You Entered Null Value");
		}
		
	}	
	void Ask_User_To_Take_Quiz()
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("Are you ready to take Quiz ?Yes/No");
	String Quiz=sc.nextLine();
	Quiz=Quiz.toLowerCase();
	String a="no";
	String b="yes";
	if(Quiz.equals(a))
	{
	System.out.println("U choosed No,So u r terminated from Quiz");
	System.out.println("BYE..............");
	System.out.println("*******************************");
	}
	else if (Quiz.equals(b))
	{
		System.out.println("U choosed Yes");
		System.out.println("Welcome to Quiz Game");
		System.out.println("Are You Ready For The Quiz");
		System.out.println("Lets Start The Game");
		System.out.println("*******************************");
	}
	else
	{
		System.out.println("Wrong Input");
		System.out.println("Enter Once Again");
		Ask_User_To_Take_Quiz();
		
		
	}
	}
	 void display()
	 {
		 System.out.println("Your Total Amount:"+Amount);
		 
	 }
	 void certificate()
	 {
		if(marks==10) {
			
		 System.out.println("***********************************");
		 System.out.println("*** Certificate of Verification ***");
		 System.out.println("***      Approved by NACC       ***");
		 System.out.println("***      Name:"+Name+"          ***");
		 System.out.println("***       Age:"+Age+"           ***");
		 System.out.println("***   Eduaction:"+Education+"   ***");
		 System.out.println("***      City:"+ City+"         ***");
		 System.out.println("***      Marks:"+marks+"        ***");
		 System.out.println("***     Amount:"+Amount+"       ***");
		 System.out.println("***********************************");
	 }
}
}
class Rules extends Thread
{
	void Print_Rules()
	{
		try {
		System.out.println("Rule 1:");
		System.out.println("You Will Be Given 10 Questions,Each Question carries 1 Mark");
		Thread.sleep(4000);
		System.out.println("Rule 2:");
		System.out.println("For Every Correct Answer You Will Get 10,000 Ruppes");
		Thread.sleep(4000);
		System.out.println("Rule 3:");
		System.out.println("You Will Be Given  2 LifeLines");
		System.out.println("LifeLine 1:Auditons Poll");
		System.out.println("LifeLine 2:50/50");
		
		Thread.sleep(4000);
		System.out.println("Rule 4:");
		System.out.println("Each Line Life Can Be Used Only Once");
		Thread.sleep(4000);
		System.out.println("Rule 5:");
		System.out.println("If You Chooses Correct Answer Your Amount Will Increased");
		System.out.println("If You Chooses Wrong Answer You Will Get Terminated");
		Thread.sleep(4000);
		System.out.println("Rule 6:");
		System.out.println("Before Answering Any Question Think And Answer The Question");
		Thread.sleep(4000);
		System.out.println("All The Best");
		System.out.println("Lets Get Started");
		System.out.println("*******************************");
		Thread.sleep(2000);
	}
		catch(Exception e)
		{
			System.out.println("Exception Occured");
		}
	}
}
	

