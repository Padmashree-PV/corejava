package exceptionhandling;

public class numberformatexception {
	public static void main(String[] args) {
		String value="ABC";
	try {
		int number=Integer.parseInt(value);
		System.out.println(number);
	}
	catch(NumberFormatException e) {
		System.out.println("invalid format number");
		System.out.println(e.getMessage());
	}
}
}
