package Abstraction;

public class office implements Interfacetest,interfacetest1{
	public void learn() {
		System.out.println("Employee learns");
	}
	public void teach() {
		System.out.println("Employee teach");
	}

	public static void main(String[] args) {
		office o=new office();
		o.learn();
		o.teach();
		// TODO Auto-generated method stub

	}

}
