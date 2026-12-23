package exceptionhandling;
	import java.io.*;
public class arithmeticexception {
	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int d=a/b;
			System.out.println(d);
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
	}
}
