//Write a java program to check Number Is Prime Number or Not
import java.util.*;
public class Loop21 
{

    public static void main(String x[])
	{
        Scanner sc= new Scanner(System.in);
		System.out.print("Enter a number: ");
        int num =sc.nextInt();
		int i=2;
		boolean result;
        while (i <num) 
		{
            if (num % i == 0) 
			{
			  
              System.out.println("Prime number");
            }
			else
			{
				System.out.println("Not prime");
			}
            i++;
        }

    }
}