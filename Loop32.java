//Write a java program to display 1 to nth Strong Number.//
import java.util.*;
public class Loop32
{
    public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int i = 1; 
        while (i <= n) 
		{
            int num = i;
            int sum = 0;

            int temp = num;
            while (temp > 0)
			{
                int digit = temp % 10;

                // calculate factorial of digit
                int fact = 1;
                int j = 1;
                while (j <= digit) 
				{
                    fact = fact * j;
                    j++;
                }

                sum += fact;
                temp /= 10;
            }

            if (sum == num) 
			{
                System.out.print(num + " ");
            }

            i++;
        }
    }
}
