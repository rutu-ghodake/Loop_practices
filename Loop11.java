//Write a java program to calculate the sum of digits in a number.
import java.util.*;
class Loop11
{
   public static void main(String[] args)
   {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter the number");
	 int no,sum=0;
	 int i=0;
	 no=sc.nextInt();
	 while(no!=0)
	 {
	   int n=no%10;//123
	   sum=sum+n;
	   no=no/10;
	  
	 }
	 System.out.println("no.of digit of"+sum);
   }
}