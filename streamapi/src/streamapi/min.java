package streamapi;
	import java.util.*;
public class min {
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(50,30,5,20);
		int min=numbers.stream()
		.min(Integer::compareTo)
		.orElseThrow();
		System.out.println(min);
		int max=numbers.stream()
		.max(Integer::compareTo)
		.orElseThrow();
		System.out.println(max);
	}
}
