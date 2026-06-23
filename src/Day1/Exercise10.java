package Day1;
import java.util.*;
public class Exercise10 {
	public static void temp(int a,int b) {
		int temp=a;
		a=b;
		b=temp;
		System.out.println("a and b swapped with temp:a is "+a+" b is "+b);
		System.out.println("without temp:");
	}
	public static void withouttemp1(int a,int b) {
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("without temp method 1: "+a+" "+b);
	}
	public static void withouttemp2(int a,int b) {
		a=a*b;
		b=a/b;
		a=a/b;
		System.out.println("without temp method 2: "+a+" "+b);
	}
	public static void withouttemp3(int a,int b) {
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println("without temp method 3: "+a+" "+b);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number1: ");
		int a=sc.nextInt();
		System.out.println("Enter number2: ");
		int b=sc.nextInt();
		temp(a,b);
		withouttemp1(a,b);
		withouttemp2(a,b);
		withouttemp3(a,b);
	}
	
}
