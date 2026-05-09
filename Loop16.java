//Write a java program to find power of a number.
import java.util.*;
public class Loop16
{
   public static void main(String[] args)
   {
     Scanner sc=new Scanner(System.in);
	 int base,index,p=1,i;
	 System.out.println("Enter the base");
	  base=sc.nextInt();
	 System.out.println("Enter the index");
	  index=sc.nextInt();
	  i=1;
	 while(i<=index)
	 {
	   p=p*base;
	   i++;
	  
	 }
	 System.out.println("p:"+p);
   }
}