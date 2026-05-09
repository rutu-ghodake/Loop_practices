//Write a java program to Check Number Is Duck Number or Not.
import java.util.*;
public class Loop23
{  
	public static void main(String x[])
	{  
		Scanner sc= new Scanner(System.in);
	    int no,rem;
		boolean flag=false;
		System.out.println("Enter number from keyboard");
		no=sc.nextInt();
		while(no!=0)
		{
		   rem  = no % 10;
		   no  = no /10;
		   if(rem == 0)
		   { 
			flag=true;
		   }
		}
		 if(flag)
		   { 
			System.out.println("Number is duck");
		   }
		   else
		   {
		      System.out.println("Number is not duck");
		   }
	}
}
