package Day1;
import java.util.Scanner;
public class Exercise8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 subs:");
		int[] arr=new int[5];
		for(int i=0;i<5;i++) {
			arr[i]=sc.nextInt();
		}
		int t=0;
		for(int j=0;j<5;j++) {
			t+=arr[j];
		}
		System.out.println("Total marks:"+t);
		System.out.println("Average marks:"+t/5);
		System.out.println("Percentage:"+(t/5)*100);
	}

}
