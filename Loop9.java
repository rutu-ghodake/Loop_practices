//Write a java program to print a multiplication table of any number
import java.util.*;
class Loop9
{
   public static void main(String[] args)
   {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter the number");
	 int no,tab=0;
	 no=sc.nextInt();
	 int i=1;
	 while(i<=10)
	 {
	   tab=no*i;
	   System.out.println("tab:"+tab);
	   i++;
	 }
   }
}