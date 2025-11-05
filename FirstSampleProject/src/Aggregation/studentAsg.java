package Aggregation;

public class studentAsg {
	String name;
	int rollno;
	AddressAsg adsg;
	studentAsg(String name,int rollno,AddressAsg adsg){
		this.name=name;
		this.rollno=rollno;
		this.adsg=adsg;
		
	}
	public void display() {
		System.out.println(name);
		System.out.println(rollno);
		System.out.println(adsg.city);
		System.out.println(adsg.state);
		System.out.println(adsg.country);
		
	}

	public static void main(String[] args) {
		AddressAsg aasg=new AddressAsg("Trivandrum","Kerala","India");
		studentAsg sasg=new studentAsg("Karthika",1234,aasg);
		sasg.display();
		
		
		// TODO Auto-generated method stub

	}

}
