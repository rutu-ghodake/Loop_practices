import java.util.Scanner;
public class Loop27
 {
    public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        int slow = num, fast = num;
        while (true)
		{
            slow = sumOfSquares(slow);               
            fast = sumOfSquares(sumOfSquares(fast));

            if (slow == 1 || fast == 1) 
			{ 
                System.out.println(num + " is a Happy Number.");
                break;
            }

            if (slow == fast) 
			{
                System.out.println(num + " is NOT a Happy Number.");
                break;
            }
        }
    }

    public static int sumOfSquares(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }
}
