package Abstraction;

public class bmw extends car{
	public void break1() {
		System.out.println("BMW breaks");
		
	}
	public void AcOn() {
		System.out.println("Ac On");
		
	}

	public static void main(String args[]) {
		bmw b=new bmw();
		b.break1();
		b.AcOn();
		b.music();
		benz bz=new benz();
		bz.break1();
	}
}
