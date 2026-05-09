//Write a java program to display 1 to nth Perfect Number.
import java.util.Scanner;
public class Loop30
 {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
		System.out.print("Enter n: ");
        int n = sc.nextInt();
		System.out.println("Perfect numbers from 1 to " + n + " are:");

        int num = 1; 
        while (num <= n)
		{
            int sum = 0;
            int i = 1;
            while (i <= num / 2)
			{
                if (num % i == 0) 
				{
                    sum += i;
                }
                i++;
            }

            if (sum == num && num != 0) {
                System.out.print(num + " ");
            }

            num++;
        }
    }
}
