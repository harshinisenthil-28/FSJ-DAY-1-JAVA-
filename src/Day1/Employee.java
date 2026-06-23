package Day1;
import java.util.*;
public class Employee {
	int eid;
	String ename;
	String edept;
	void display() {
		System.out.println("employee id: "+eid);
		System.out.println("employee name: "+ename);
		System.out.println("employee dept: "+edept);
	}
	public static void main(String[] args) {
		Employee e1=new Employee();
		e1.eid=101;
		e1.ename="Harsh";
		e1.edept="cse";
		e1.display();
	}
}
