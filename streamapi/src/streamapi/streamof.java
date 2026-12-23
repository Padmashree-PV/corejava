package streamapi;
	import java.util.stream.*;
public class streamof {
	public static void main(String[] args) {
		Stream<String> s=Stream.of("java","react","flutter");
		s.forEach(System.out::println);
	}
}
