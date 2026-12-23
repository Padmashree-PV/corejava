package lambdaexpression;
	import java.util.function.Predicate;
public class predicate2 {
	public static void main(String[] args) {
		Predicate<Integer> p1=n->n>10;
		Predicate<Integer> p2=n->n<50;
		System.out.println(p1.and(p2).test(30));
		System.err.println(p1.or(p2).test(25));
		System.out.println(p1.negate().test(5));
	}
}
