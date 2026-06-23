package Day1;

public class Cars {
	String brand;
	String model;
	long price;
	void display() {
		System.out.println("Car brand: "+brand);
		System.out.println("Car model: "+model);
		System.out.println("Car  price: "+price);
	}
	public static void main(String[] args) {
		Cars c1=new Cars();
		c1.brand="BMW";
		c1.model="new";
		c1.price=10000000000000L;
		c1.display();
		Cars c2=new Cars();
		c2.brand="Audi";
		c2.model="old";
		c2.price=10000000L;
		c2.display();
	}
	

}
