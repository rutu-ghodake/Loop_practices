// Write a java program to display 1 to nth Armstrong Number.//
import java.util.Scanner;
public class Loop33
 {
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.println("Armstrong numbers from 1 to " + n + " are:");
        int i = 1;
        while (i <= n)
		{
            if (isArmstrong(i)) 
			{
                System.out.print(i + " ");
            }
            i++;
        }
    }
    public static boolean isArmstrong(int num)
	{
        int temp = num, digits = 0, sum = 0;
        int t = temp;
        while (t > 0) 
		{
            digits++;
            t /= 10;
        }

        t = num;
        while (t > 0)
		{
            int digit = t % 10;
            int power = 1, j = 1;
            while (j <= digits) { // manual power calculation (instead of Math.pow)
                power *= digit;
                j++;
            }
            sum += power;
            t /= 10;
        }

        return sum == num;
    }
}
