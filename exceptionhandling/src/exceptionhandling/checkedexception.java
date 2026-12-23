package exceptionhandling;
	import java.io.*;
public class checkedexception {
	public static void main(String[] args) {
		try {
			FileReader file=new FileReader("student.txt");
			System.out.println("file opened by chandan");
			file.close();
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
