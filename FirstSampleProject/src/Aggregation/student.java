package Aggregation;

public class student {
	String name;
	int id;
	college cl;
	student(String name,int id,college cl){
		this.name=name;
		this.id=id;
		this.cl=cl;
	}
	public void display() {
		System.out.println("name= "+name);
		System.out.println("id="+id);
		System.out.println("college address= "+cl.city);
		System.out.println(cl.state);
		System.out.println(cl.country);
		
		
	}

	public static void main(String[] args) {
		college clg=new college("Tvm","kerala","India");
		student st=new student("karthika",1234,clg);
		st.display();
		// TODO Auto-generated method stub

	}

}
