package lambdaexpression;

public class demo2 {
	public static void main(String[] args) {
		Runnable r=()->{
			System.out.println("hello java 8");
		};
		r.run();
	}
}
