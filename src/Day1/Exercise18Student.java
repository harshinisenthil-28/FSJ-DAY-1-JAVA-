package Day1;
public class Exercise18Student {
	private int id;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id=id;
	}
	public static void main(String[] args) {
		Exercise18Student e1=new Exercise18Student();
		e1.setId(101);
		System.out.println(e1.getId());
	}
}
