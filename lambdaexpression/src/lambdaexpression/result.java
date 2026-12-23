package lambdaexpression;
	import java.util.function.Predicate;
public class result {
	public static void main(String[] args) {
		Predicate<Integer> result= marks->marks >=40;
		System.out.println("student 1 "+ result.test(20));
		System.out.println("student 2 "+ result.test(99));
	}
}
