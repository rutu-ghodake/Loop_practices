//Write a java program to print all ASCII characters with their values.
import java.util.*;
public class Loop15
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		int i=1;
		int limit=256;
		while(i<=limit)
		{
			System.out.printf("%c=%d",(char)i,i);
			i++;
		}
	}
}