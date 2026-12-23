package streamapi;
	import java.util.stream.*;
	import java.util.*;
public class streamfilter {
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(10,15,20,25,30,35,40);
		numbers.stream()
		.filter(n->n%2==0)
		.forEach(System.out::println);
	}
}
