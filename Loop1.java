//Write a java program to print all natural numbers from 1 to n. using while loop
import java.util.*;
public class Loop1
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the natural number");
		int a=sc.nextInt();
		int i=1;
		while (i<=a)
		{
			System.out.println(i+"");
			i++;
		}
	}
}