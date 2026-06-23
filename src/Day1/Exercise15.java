package Day1;
public class Exercise15 {
	int id;
	String name;
	Exercise15(){
		System.out.println("Default constructor");
	}
	Exercise15(int id){
		this.id=id;
		System.out.println("id"+id);
	}
	Exercise15(int id,String name){
		this.id=id;
		this.name=name;
		System.out.println(id+ name);
	}
	public static void main(String[] args) {
		Exercise15 e1=new Exercise15();
		Exercise15 e2=new Exercise15(101);
		Exercise15 e3=new Exercise15(118,"Harsh");
		
	}

}
