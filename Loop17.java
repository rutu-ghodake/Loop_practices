//Write a java program to find all factors of a number.
import java.util.*;
public class Loop17
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int no=sc.nextInt();
		int i=1;
		while(i<no)
		{
			if(no%i==0)
			{
			System.out.println(i);
			}
				i++;
		}
		
	}
}