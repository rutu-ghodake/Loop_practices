//Write a java program to find the sum of all even numbers between 1 to n
import java.util.*;
class Loop7
{
   public static void main(String[] args)2
   {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter nth value");
	 int n=sc.nextInt();
	 int i=2,sum=0;
	 while(i<=n)
	 {
	   sum=sum+i;
	   i+=2;
	 }
	 System.out.println("Sum of even "+n+" natural numbers = "+sum);
	 
   
   }
}