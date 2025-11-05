package SuperKeyword;

public class child extends parent{
	child(){
		super();
		System.out.println("inside child constructor");
	}
	public void show() {
		super.show();
		System.out.println("inside child show");
		System.out.println(super.age);
	}

	public static void main(String[] args) {
		child c=new child();
		c.show();
		
		
		// TODO Auto-generated method stub

	}

}
