//Write a java program to count the number of digits in a number
import java.util.*;
class Loop10
{
   public static void main(String[] args)
   {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter the number");
	 int no,count=0;
	 no=sc.nextInt();
	 while(no!=0)
	 {
	   no=no/10;
	   System.out.println("no:"+no);
	   ++count;
	 }
	 System.out.println("no.of digit of"+count);
   }
}