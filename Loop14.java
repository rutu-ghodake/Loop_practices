//Write a java program to check whether a number is palindrome or not.
import java.util.*;
class Loop14
{
   public static void main(String[] args)
   {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter the number");
	 int no=sc.nextInt();
	 int rem,rev=0;
	 int temp=no;
	 int i=no;
	 while(no>0)
	 {
	   rem=no%10;
	   rev=rev*10+rem;
	   no=no/10;
	  
	 }
	 System.out.println("number is:"+temp);
	 System.out.println((temp==rev)?"Palindrome":"Not Palindrome");
   }
}