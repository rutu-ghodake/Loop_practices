//Write a java program to enter a number and print its reverse.
import java.util.*;
class Loop13
{
   public static void main(String[] args)
   {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter the number");
	 int no,n,rem,rev=0;
	 int i=0;
	 no=sc.nextInt();
	 while(no!=0)
	 {
	   rem=no%10;
	   rev=rev*10+rem;
	   no=no/10;
	  
	 }
	 System.out.println("no.of digit of"+rev);
   }
}