package Day1;
public class Exercise16 {
	int id;
	String name;
	Exercise16(int id,String name){
		this.id=id;
		this.name=name;
	}
	void display() {
		System.out.println("id: "+id);
		System.out.println("name: "+name);
	}
	public static void main(String[] args) {
		Exercise16 ex1=new Exercise16(101,"Harshu");
		ex1.display();
	}

}
