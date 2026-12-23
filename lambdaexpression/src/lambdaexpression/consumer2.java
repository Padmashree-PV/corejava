package lambdaexpression;
	import java.util.function.Consumer;
public class consumer2 {
	public static void main(String[] args) {
		Consumer<String> c1=name-> System.out.println("student "+ name);
		Consumer<Integer> c2=marks-> System.out.println("student "+ marks);
		c1.accept("shree");
		c2.accept(90);
	}
}
