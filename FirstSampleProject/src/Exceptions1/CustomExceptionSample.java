package Exceptions1;

public class CustomExceptionSample {
	public static void checkAge(int age) throws InvalidAgeException {
	if(age<18) {
		throw new InvalidAgeException("you must be 18 or above");
	}
	else {
		System.out.println("Access granted");
	}
}

public static void main(String[] args) {
	try{
		checkAge(14);
	}
	catch(InvalidAgeException Ie) {
		System.out.println(Ie.getMessage());
	
	}
	finally {
		System.out.println("finally block");
	}
	
	// TODO Auto-generated method stub

}

	

}
