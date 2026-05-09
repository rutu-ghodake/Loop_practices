//Write a java program to find the first and last digit of a number.
import java.util.*;
public class Loop18
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int no=sc.nextInt();
		int i,Firstdigit,lastdigit=0;
		i=0;
		lastdigit=no%10;
		while(no>=10)
		{
			no=no/10;
		}
		 Firstdigit=no;
		 i++;
		 System.out.println("Firstdigit:"+Firstdigit);
		 System.out.println("lastdigit:"+lastdigit);
	}
}
		