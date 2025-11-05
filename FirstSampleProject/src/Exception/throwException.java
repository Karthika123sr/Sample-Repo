package Exception;

public class throwException {
	public static void checkAge(int age) throws ArithmeticException {
		if(age<18) {
			throw new ArithmeticException("you must be 18 or above");
		}
		else {
			System.out.println("Access granted");
		}
	}

	public static void main(String[] args) {
		try{
			checkAge(14);
		}
		catch(ArithmeticException ae) {
			System.out.println(ae.getMessage());
		
		}
		finally {
			System.out.println("finally block");
		}
		
		// TODO Auto-generated method stub

	}

}
