//Write a java program to display 1 to nth Prime Number.
import java.util.Scanner;
public class Loop29
 {
    public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
		int num = 2; 
        while (num <= n) {
            int i = 2;
            boolean isPrime = true;
            while (i <= num / 2) 
			{
                if (num % i == 0) 
				{
                    isPrime = false;
                    break;
                }
                i++;
            }

            if (isPrime) 
			{
                System.out.print(num + " ");
            }

            num++;
        }
    }
}
