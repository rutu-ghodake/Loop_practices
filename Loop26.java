//Write a java program to Check Number Is Neon Number or Not.
import java.util.*;
public class Loop26
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int no=sc.nextInt();
		int sum=0;
		int square=no*no;
		int temp=square;
		while(temp>0)
		{   
			int digit=temp%10;
			sum+=digit;
			temp/=10;
	    }
		if(sum==no)
		{
			System.out.println("Neon number");
		}
		else
		{
		  System.out.println("Not Neon number");
		}
	}
}