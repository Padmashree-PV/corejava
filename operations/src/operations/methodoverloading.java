package operations;

public class methodoverloading {
	static void dog() {
		System.out.println("hello");
	}
	static void dog(int a,int b) {
		System.out.println("hi");
	}
	static void dog(int c,float d) {
		System.out.println("Bye");
	}
	public static void main(String[] args) {
		dog();
		dog(10,20);
		dog(10,20f);
	}
}
