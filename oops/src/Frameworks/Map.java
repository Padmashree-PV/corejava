package Frameworks;
	import java.util.*;
public class Map {
	public static void main(String[] args) {
		HashMap<Integer,String> s=new HashMap<>();
		s.put(101,"shree");
		s.put(102,"hema");
		s.put(103,"lithi");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("lithi"));
		System.out.println(s.size());
		s.remove(101);
		System.out.println(s);
		s.clear();
		System.out.println(s);
	}
}
