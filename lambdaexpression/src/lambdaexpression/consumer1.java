package lambdaexpression;
	import java.util.function.Consumer;
public class consumer1 {
	public static void main(String[] args) {
		Consumer<String> s=name-> System.out.println("student " + name);
		s.accept("chandan");
	}
}
