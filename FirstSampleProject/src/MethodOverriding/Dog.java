package MethodOverriding;

public class Dog extends Animal{
	public void run() {
		System.out.println("Dog runs");
		
	}
	public void sound() {
		System.out.println("Dog makes sound");
	}

	public static void main(String[] args) {
		Dog dg=new Dog();
		dg.run();
		dg.sound();
		dg.eat();
		Animal al=new Animal();
		al.sound();
		// TODO Auto-generated method stub

	}

}
