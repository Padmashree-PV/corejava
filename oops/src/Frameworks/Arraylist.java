package Frameworks;
	import java.util.*;
public class Arraylist {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("shree");
		s.add("lithika");
		s.add("hemanth");
		s.add("hemavathi");
		s.add("viswanadan");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(2, "padma shree");
		System.out.println("students"+s);
		s.remove("hemanth");
		System.out.println("students"+s);
		System.out.println("size"+s.size());
		System.out.println("is shree present"+s.contains("shree"));
		
	}
}
