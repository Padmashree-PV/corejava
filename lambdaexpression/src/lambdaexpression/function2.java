package lambdaexpression;
	import java.util.function.Function;
public class function2 {
	public static void main(String[] args) {
		Function<Integer,Integer> f1=n->n+10;
		Function<Integer,Integer> f2=n->n*2;
		System.out.println(f1.andThen(f2).apply(10));
		System.out.println(f1.compose(f2).apply(10));
	}
}
