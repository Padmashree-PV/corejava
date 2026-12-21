package lambdaexpression;
	interface Message{
		void display(String name);
	}
public class demo3 {
	public static void main(String[] args) {
		Message m=name->{
			System.out.println("welcome to "+name);
		};
		m.display("java");
	}
}
