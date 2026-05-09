//Write a java program to print all natural numbers in reverse (from n to 1). using a while loop.
import java.util.*;
public class Loop2
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the natural numbers");
		int a=sc.nextInt();
		int i=1;
		while(a>=i)
		{
			System.out.println(a+"");
			a--;
		}
	}
}