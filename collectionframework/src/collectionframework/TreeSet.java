package collectionframework;
	import java.util.*;
public class TreeSet {
	public static void main(String[] args){
		TreeSet<Integer> marks=new TreeSet<>();
		marks.add(10);
		marks.add(40);
		marks.add(50);
		marks.add(80);
		System.out.println(marks);
		System.out.println("first element: "+marks.first());
		System.out.println("last element: "+marks.last());
		System.out.println("higher element: "+marks.higher(40));
		System.out.println("lower element: "+marks.lower(40));
		System.out.println(marks);
	}
}
