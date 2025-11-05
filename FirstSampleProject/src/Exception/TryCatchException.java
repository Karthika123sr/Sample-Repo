package Exception;

public class TryCatchException {

	public static void main(String[] args) {
		int a=10;
		int b=0;
		int d[]= {1,2,3};
		try {
		//int c=a/b;
		//System.out.println(c);
		int result=d[5]/0;
		}
		catch(ArithmeticException ae) {
			ae.printStackTrace();
			System.out.println("Caught arithematic exception cant divide by 0");
		}
		
		catch(ArrayIndexOutOfBoundsException ie) {
			ie.printStackTrace();
			System.out.println(ie.getMessage());
			System.out.println("Caught Array index out of bound exception ");
		}
		finally {
			System.out.println("Finally block executes");
		}
		
		
		// TODO Auto-generated method stub

	}

}
