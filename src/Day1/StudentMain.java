package Day1;
import java.util.Scanner;
public class StudentMain {
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter no of students: ");
			int n=sc.nextInt();
			Student[] s=new Student[n];
			for(int i=0;i<n;i++) {
				System.out.println("Enter id: ");
				int id=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter name: ");
				String name=sc.next();
				System.out.println("Enter dept: ");
				String dept=sc.next();
				s[i]=new Student(id,name,dept);
			}
			for(int j=0;j<n;j++) {
				System.out.println("Students details of "+(j+1));
				s[j].display();
			}
		}

}
