package exceptionhandling;
	class InvalidAgeException extends RuntimeException{
		InvalidAgeException(String message){
			super(message);
		}
	}
public class custom2 {
	static void checkAge(int age) {
		if(age<18) {
			throw new InvalidAgeException("age must be 18 or above");
		}
		System.out.println("registration is complete");
	}
	public static void main(String[] args) {
		try {
			checkAge(20);
		}
		catch(InvalidAgeException e) {
			System.out.println(e.toString());
		}
	}
}
