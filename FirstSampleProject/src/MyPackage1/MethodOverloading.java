package MyPackage1;

public class MethodOverloading {
	
	public void sum(int a, int b) {
		System.out.println(a+b);
	}
	public void sum(float a, int b) {
		System.out.println(a+b);
	}
	public void sum(int a, float b) {
		System.out.println(a+b);
	}
	public void sum(int a,int b,int c) {
		System.out.println(a+b+c);
	}

	public static void main(String[] args) {
		MethodOverloading mo=new MethodOverloading();
		mo.sum(1,2);
		mo.sum(3,4,5);
		mo.sum(2.5f,3);
		mo.sum(6, 7.9f);
		// TODO Auto-generated method stub

	}

}
