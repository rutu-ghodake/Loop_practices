//Write a java program to enter a number and print it in words//
import java.util.*;
public class Loop35
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int rev=0;
		int n=num;
		while (n > 0)
		{
            rev = rev * 10 + (n % 10);
            n = n / 10;
        }
		System.out.println("In words:");
		while(rev>0)
		{
			case 0:System.out.println("Zero");
			case 1:System.out.println("One");
			case 2:System.out.println("Two");
			case 3:System.out.println("Three");
			case 4:System.out.println("Four");
			case 5:System.out.println("Five");
			case 6:System.out.println("Six");
			case 7:System.out.println("Seven");
			case 8:System.out.println("Eight");
			case 9:System.out.println("Nine");
			
		}
	}
}