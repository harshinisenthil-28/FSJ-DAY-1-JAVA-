package Day1;
import java.util.*;
public class Student {
	int id;
	String name;
	String dept;
	Student(int id,String name,String dept){
		this.id=id;
		this.name=name;
		this.dept=dept;
	}
	void display() {
		System.out.println("Id:"+id);
		System.out.println("Name: "+name);
		System.out.println("Department: "+dept);
	}
}
