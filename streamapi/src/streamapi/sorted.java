package streamapi;
	import java.util.*;
public class sorted {
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(5,7,8,9,3,4,2,6);
		numbers.stream()
		.sorted()
		.forEach(System.out::println);
		System.out.println("\n");
		numbers.stream()
		.sorted(Comparator.reverseOrder())
		.forEach(System.out::println);
	}
}
