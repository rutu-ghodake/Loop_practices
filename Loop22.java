//Write a java program to Check Number Is Perfect Number or Not
import java.util.*;
public class Loop22
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int no=sc.nextInt();
		int i,sum=0;
		i=1;
		while(i<no)
		{
			if(no%i==0)
			{
				sum=sum+i;
			}
			i++;
		}
		 String msg=no==sum?"Number is perfect":"Number is not Perfect";
		 System.out.println(msg);
	}
}