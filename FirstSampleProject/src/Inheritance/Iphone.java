package Inheritance;

public class Iphone extends Phone{
	int price=1233444;
	public void music() {
		System.out.println("Music On");
	}
	public static void main(String args[]) {
		Iphone i=new Iphone();
		System.out.println(i.model);
		System.out.println(i.price);
		i.music();
		i.PowerOn();
		Samsung s=new Samsung();
		System.out.println(s.model);
		System.out.println(s.colour);
		s.camera();
		s.PowerOn();
		
	}

}
