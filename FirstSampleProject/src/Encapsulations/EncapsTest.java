package Encapsulations;

public class EncapsTest {
	private String name;
	private int age;
	public void setName(String name) {
		this.name=name;
	
	}
	public void setAge(int age) {
		this.age=age;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	

	public static void main(String[] args) {
		EncapsTest et=new EncapsTest();
		
		
		et.setName("Anu");
		et.setAge(20);
		System.out.println(et.getName());
		System.out.println(et.getAge());
		
// TODO Auto-generated method stub

	}

}
