//Write a java program to find the frequency of each digit in a given integer.//
import java.util.Scanner;
public class Loop34
 {
    public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        int temp = num;
        int[] freq = new int[10]; 
        while (temp > 0)
		{
            int digit = temp % 10;  
            freq[digit]++;          
            temp /= 10;           
        }

        System.out.println("Digit frequencies in " + num + ":");
        int i = 0;
        while (i < 10)
		{
            if (freq[i] > 0) 
			{
                System.out.println(i + " occurs " + freq[i] + " times");
            }
            i++;
        }
    }
}
