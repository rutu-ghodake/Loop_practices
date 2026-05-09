////Write a java program to Check Number Is Strong Number or Not.
import java.util.*;
public class Loop24
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int no=sc.nextInt();
		int sum=0,temp=no;
		while(no>0)
		{   int rem=no%10;
			int i=1,fact=1;
			while(i<=rem)
			{
			fact=fact*i;
			i++;
			}
			sum=sum+fact;
			no=no/10;
	  }
	  if(sum==temp)
	  {
			System.out.println("Strong number");
	  }
	  else
	  {
		  System.out.println("Not Strong number");
	  }
	}
}
		