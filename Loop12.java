//Write a java program to calculate the product of digits in a number.
import java.util.*;
class Loop12
{
   public static void main(String[] args)
   {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter the number");
	 int no,rem,product=1;
	 no=sc.nextInt();
	 while(no>0)
	 {
	   rem=no%10;
	   product=product*rem;
	   no=no/10;
	  
	 }
	 System.out.println("no.of digit of"+product);
   }
}