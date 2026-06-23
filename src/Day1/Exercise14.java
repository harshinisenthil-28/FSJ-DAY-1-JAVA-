package Day1;
public class Exercise14 {
	int id;
	String name;
	Exercise14(int id,String name){
		this.id=id;
		this.name=name;
	}
	void display() {
		System.out.println("id: "+id);
		System.out.println("name: "+name);
	}
	public static void main(String[] args) {
		Exercise14 e1=new Exercise14(101,"Harshu");
		e1.display();
		Exercise14 e2=new Exercise14(120,"Surya");
		e2.display();
	}
}
