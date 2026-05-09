//Write a java program to display 1 to nth Duck Number.//
import java.util.*;
public class Loop31
 {
    public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int i = 1; // start from 1
        while (i <= n)
		{
            int num = i;
            boolean hasZero = false;
        // check if number contains zero (not counting leading zeros, as int never stores them)
            int temp = num;
            while (temp > 0)
			{
                if (temp % 10 == 0) 
				{
                    hasZero = true;
                    break;
                }
                temp /= 10;
            }

            if (hasZero) {
                System.out.print(i + " ");
            }

            i++; // move to next number
        }
    }
}
