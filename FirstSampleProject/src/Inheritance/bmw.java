package Inheritance;

public class bmw extends car{
	public void AcOn() {
		System.out.println("Ac On");
	}
	public static void main(String args[]) {
		bmw b=new bmw();
		b.start();
		b.music();
		b.AcOn();
		System.out.println(b.colour);
		System.out.println(b.model);
		System.out.println(b.price);
		
		
	}

}
