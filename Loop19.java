//Write a java program to find the sum of the first and last digit of a number.
import java.util.*;
public class Loop19
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int no=sc.nextInt();
		int i,Firstdigit,lastdigit,sum=0;
		i=0;
		lastdigit=no%10;
		while(no>=10)
		{
			no=no/10;
		}
		 Firstdigit=no;
		 sum=no+lastdigit;
		 i++;
		 System.out.println("sum:"+sum);
	}
}