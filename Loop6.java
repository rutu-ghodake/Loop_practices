//Write a java program to find the sum of all natural numbers between 1 to n
import java.util.*;
class Loop6
{
   public static void main(String[] args)
   {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter nth value");
	 int n=sc.nextInt();
	 int i=1,sum=0;
	 while(i<=n)
	 {
	   sum=sum+i;
	   i++;
	 }
	 System.out.println("Sum of first "+n+" natural numbers = "+sum);
	 
   
   }
}