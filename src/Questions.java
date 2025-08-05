import java.util.Scanner;
public class Questions{
	int Answer;
	int marks=0;
	long Amount=0l;
	int correct;
	int  wrong;
	int Swap=1;
	int Fifty_Fifty=1;
	int Audions_poll=1;
	void Correct_Answer()
	{
		System.out.println("***Congraulations***");
		System.out.println("It Is Correct Answer");
		System.out.println("We Will Move To Another Question");
		System.out.println("*******************************");
	}
	void Wrong_Answer()
	{
		System.out.println("Sorry You Are Failed");
		System.out.println("Failure Is The Steping Stone Of Suceess");
		System.out.println("Try Again");
		System.out.println("Never Give Up");
	}
	void Question1()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Question 1:");
		System.out.println("In Which Year The Titanic Sink ?");
		System.out.println("Option 1:1970");
		System.out.println("Option 2:1953");
		System.out.println("Option 3:1912");
		System.out.println("Option 4:1910");
		 
		 System.out.println("U want LifeLine yes/no");
		 
		 String lifeline=sc.next();
		 lifeline.toLowerCase();
		 String a="yes";
		 if(lifeline.equals(a))
		 {
			 Ask_LifeLine(3,1); 
		 }
		System.out.println("Enter Your Answer:");
		int Answer=sc.nextInt();
		if(Answer==3)
		{
			Correct_Answer();
			marks++;
			Amount=Amount+10000;
			System.out.println("Your marks is:"+marks);
			Question2();
			
		}
		else
		{
			Wrong_Answer();
			
		}
		 }
		
	void Question2()	
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Question 2:");
		System.out.println("Which planet has the most moons?\r\n"
				+ "1.Jupiter\r\n"
				+ "2.Saturn\r\n"
				+ "3.Neptune\r\n"
				+ "4.Uranus\r\n");
		System.out.println("U want LifeLine yes/no");
		 
		 String lifeline=sc.next();
		 lifeline.toLowerCase();
		 String a="yes";
		 if(lifeline.equals(a))
		 {
			 Ask_LifeLine(2,1); 
		 }
		System.out.println("Enter Your Answer:");
		int Answer=sc.nextInt();

		if(Answer==2)
		{
			Correct_Answer();
			marks++;
			Amount=Amount+10000;
			System.out.println("Your marks is: "+marks);
			Question3();
		}
		
		else
		{
			Wrong_Answer();
			
		}

		
	}	
	
	void Question3()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Question 3:");
		System.out.println("What country was once known as Persia?\r\n"
				+ "Option 1: Egypt\r\n"
				+ "Option 2: Iran\r\n"
				+ "Option 3: Turkey\r\n"
				+ "Option 4: Iraq\r\n");
		if (Fifty_Fifty==1 || Audions_poll==1)
		{
		System.out.println("U want LifeLine yes/no");
		 
		 String lifeline=sc.next();
		 lifeline.toLowerCase();
		 String a="yes";
		 if(lifeline.equals(a))
		 {
			 Ask_LifeLine(2,3);
		 }
		}
		else
		{
			
				 System.out.println("Ur Both LifeLines Are Over");
			 
		
		System.out.println("Enter Your Answer:");
		int Answer=sc.nextInt();
		if(Answer==2)
		{
			Correct_Answer();
			marks++;
			Amount=Amount+10000;
			System.out.println("Your marks is :"+marks);
			Question4();
		}
		else
		{
			Wrong_Answer();
			
		}
		}
		 }
	
	void Question4()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Question 4:");
		System.out.println("What is the currency code of Niger?\r\n"
				+ " 1.DMJ\r\n"
				+ " 2.XOF\r\n"
				+ " 3.QTG\r\n"
				+ " 4.SOS");
		if (Fifty_Fifty==1 || Audions_poll==1)
		{
		System.out.println("U want LifeLine yes/no");
		String lifeline=sc.next();
		 lifeline.toLowerCase();
		 String a="yes";
		 if(lifeline.equals(a))
		 {
			 Ask_LifeLine(2,4);
		 }
		}
		else
		{
			
				 System.out.println("Ur Both LifeLines Are Over");
			 
		System.out.println("Enter Your Answer:");
		int Answer=sc.nextInt();
		if(Answer==2)
		{
			Correct_Answer();
			marks++;
			Amount=Amount+10000;
			System.out.println("Your marks is: "+marks);
			Question5();
		}
		else
		{
			Wrong_Answer();
			
		}
		}
		
	}

		
	void Question5()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Question 5:");
		System.out.println("The planet Mars’sdistance from the Sun is?\r\n"
				+ " 1.227.9 million km\r\n"
				+ " 2.149.6 million km\r\n"
				+ " 3.240 million km\r\n"
				+ " 4.137.9 million km");
		if (Fifty_Fifty==1 || Audions_poll==1)
		{
 System.out.println("U want LifeLine yes/no");
		 
		 String lifeline=sc.next();
		 lifeline.toLowerCase();
		 String a="yes";
		 if(lifeline.equals(a))
		 {
			 Ask_LifeLine(1,3); 
		 }
		 }
		else
		{
			
				 System.out.println("Ur Both LifeLines Are Over");
			 

		System.out.println("Enter Your Answer:");
		int Answer=sc.nextInt();
		if(Answer==1)
		{
			Correct_Answer();
			marks++;
			Amount=Amount+10000;
			System.out.println("Your marks is: "+marks);
			Question6();
		}
		else
		{
			Wrong_Answer();
			
		}
	}
	}
	
	void Question6()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Question 6:");
		System.out.println("The atomic weight of Mendelevium is what?\r\n"
				+ "1. 98\r\n"
				+ "2. 1.008\r\n"
				+ "3. 162.5\r\n"
				+ "4. 258");
		if (Fifty_Fifty==1 || Audions_poll==1)
		{
 System.out.println("U want LifeLine yes/no");
		 
		 String lifeline=sc.next();
		 lifeline.toLowerCase();
		 String a="yes";
		 if(lifeline.equals(a))
		 {
			 Ask_LifeLine(4,2); 
		 }
		}
		else
		{
			
				 System.out.println("Ur Both LifeLines Are Over");
			 
		System.out.println("Enter Your Answer:");
		int Answer=sc.nextInt();
		if(Answer==4)
		{
			Correct_Answer();
			marks++;
			Amount=Amount+10000;
			System.out.println("Your marks is: "+marks);
			Question7();
			
		}
		else
		{
			Wrong_Answer();
			
		
		}
		}
	}
		void Question7()
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Question 7:");
			System.out.println("lieland is an island located where in the world?\r\n"
					+ "1. Netherlands\r\n"
					+ "2. Engand\r\n"
					+ "3. Botswana\r\n"
					+ "4. Spain");
			if (Fifty_Fifty==1 || Audions_poll==1)
			{
			 System.out.println("U want LifeLine yes/no");
			 
			 String lifeline=sc.next();
			 lifeline.toLowerCase();
			 String a="yes";
			 if(lifeline.equals(a))
			 {
				 Ask_LifeLine(1,3); 
			 }
			}
			else
			{
				
					 System.out.println("Ur Both LifeLines Are Over");
				 
			System.out.println("Enter Your Answer:");
			int Answer=sc.nextInt();
			if(Answer==1)
			{
				Correct_Answer();
				marks++;
				Amount=Amount+10000;
				System.out.println("Your marks is:"+marks);
				Question8();
				
			}
			else
			{
				Wrong_Answer();
				
			}
			}
		}
		void Question8()
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Question 8:");
			System.out.println("The Academy Award winning role played by actor Warner Baxter in the classic movie “In Old Arizona” was a cahracter called?\r\n"
					+ "1. Father Flanagan\r\n"
					+ "2. The Cisco Kid\r\n"
					+ "3. Peter Goodwin\r\n"
					+ "4. Stephen Ashe");
			if (Fifty_Fifty==1 || Audions_poll==1)
			{
			 System.out.println("U want LifeLine yes/no");
			 
			 String lifeline=sc.next();
			 lifeline.toLowerCase();
			 String a="yes";
			 if(lifeline.equals(a))
			 {
				 Ask_LifeLine(2,3); 
			 }
			}
			else
			{
				
					 System.out.println("Ur Both LifeLines Are Over");
				 
			System.out.println("Enter Your Answer:");
			int Answer=sc.nextInt();
			if(Answer==2)
			{
				Correct_Answer();
				marks++;
				Amount=Amount+10000;
				System.out.println("Your marks is:"+marks);
				Question9();
				
			}
			else
			{
				Wrong_Answer();
			}
			}
		}
		void Question9()
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Question 9:");
			System.out.println("The bright star “Fomalhaut” can be found in which constellation?\r\n"
					+ "1. Scorpius\r\n"
					+ "2. Orion\r\n"
					+ "3. Lyra\r\n"
					+ "4. Piscis Austrinus");
			if (Fifty_Fifty==1 || Audions_poll==1)
			{
			 System.out.println("U want LifeLine yes/no");
			 
			 String lifeline=sc.next();
			 lifeline.toLowerCase();
			 String a="yes";
			 if(lifeline.equals(a))
			 {
				 Ask_LifeLine(4,1); 
			 }
			}
			else
			{
				
					 System.out.println("Ur Both LifeLines Are Over");
				 
			System.out.println("Enter Your Answer:");
			int Answer=sc.nextInt();
			if(Answer==4)
			{
				Correct_Answer();
				marks++;
				Amount=Amount+10000;
				System.out.println("Your marks is:"+marks);
				Question10();
			}
			else
			{
				Wrong_Answer();
				
			}
			}
		}
		void Question10()
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Question 10:");
			System.out.println("Maniaphobia is the fear of what?\r\n"
					+ "1. long waits\r\n"
					+ "2. insanity\r\n"
					+ "3. the pope\r\n"
					+ "4. insects");
			if (Fifty_Fifty==1 || Audions_poll==1)
			{
			 System.out.println("U want LifeLine yes/no");
			 
			 String lifeline=sc.next();
			 lifeline.toLowerCase();
			 String a="yes";
			 if(lifeline.equals(a))
			 {
				 Ask_LifeLine(2,1); 
			 }
			}
			else
			{
				
					 System.out.println("Ur Both LifeLines Are Over");
				 
			System.out.println("Enter Your Answer:");
			int Answer=sc.nextInt();
			if(Answer==2)
			{
				Correct_Answer();
				marks++;
				Amount=Amount+10000;
				System.out.println("Your Total Marks You Got:"+marks);
			}
			else
			{
				Wrong_Answer();
			}
			}
		}

 void Ask_LifeLine(int correct,int wrong)
 { 
	 if(Fifty_Fifty==1||Audions_poll==1)
	 {
		 Scanner sc=new Scanner(System.in);
	 
		 
	 System.out.println("U have lifelines choose one from it:\r\n"
			 +"1.Fifty_Fifty\r\n"
			 +"2.Audions Poll\r\n");
	 int lifeline1=sc.nextInt();
	 switch (lifeline1)
	 {
	 case 1:
	 if(Fifty_Fifty==1)	 
	 {
		 System.out.println("U choosed Fifty_Fifty");
		 Fifty_Fifty(correct,wrong);
	 }
	else {
		        System.out.println("Fifty-Fifty Lifeline is Over.");
		    }  
	 break;
	 case 2:
	 if(Audions_poll==1)
	 {
		 System.out.println("U choosed Audions_poll") ;
		 Audions_Poll(correct,wrong);		 
		 }
	 else
	 {
		 System.out.println("Audions_Poll Lifeline is Over."); 
	 }
	 break;
	 }
	 }
		 }
	 
	 
		 void Fifty_Fifty(int correct,int wrong) 
		 {
			 System.out.println("Option " + correct);
		        System.out.println("Option " + wrong);

		        Fifty_Fifty--;
		    } 
		 void Audions_Poll(int correct,int wrong)
		 {
			 System.out.println("Option " + correct+"      70%");
		        System.out.println("Option " + wrong+"     30%");
		        Audions_poll--;

	
		 }
	 }

