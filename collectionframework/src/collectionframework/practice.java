package collectionframework;
import java.util.*;
public class practice {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> s=new LinkedHashMap<>();
		s.put(1,"shree");
		s.put(2,"hema");
		s.put(3,"lithi");
		s.put(4,"visu");
		s.put(5,"hemanth");
		System.out.println(s.containsKey(2));
		System.out.println(s.containsValue("visu"));
		System.out.println(s.size());
		s.remove(5);
		s.remove(3);
		System.out.println(s);
		System.out.println(s.replace(3,"krish"));
		s.clear();
		System.out.println(s);
		System.out.println(s.get(6));
	}
}
