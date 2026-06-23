package Day1;
import java.util.Scanner;
public class Exercise9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the basic Salary:");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println("Basic Salary:"+n);
		System.out.println("HRA 20% "+n*20/100);
		System.out.println("DA 10% "+n*10/100);
		System.out.println("TAX 5% "+(n+(n*20/100)+(n*10/100))*5/100);
		
	}

}
