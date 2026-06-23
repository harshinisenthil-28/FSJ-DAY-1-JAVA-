package Day1;

public class Exercise17 {
	private int balance=1000;
	void deposit(int dep) {
		balance+=dep;
	}
	void withdraw(int wd) {
		balance-=wd;
	}
	void checkbalance() {
		System.out.println(balance);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Exercise17 ex=new Exercise17();
		
		ex.deposit(100);
		ex.withdraw(100);
		ex.checkbalance();
	}

}
