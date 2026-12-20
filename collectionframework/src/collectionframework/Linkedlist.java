package collectionframework;
	import java.util.*;
public class Linkedlist {
	public static void main(String[] args) {
		LinkedList<String> play=new LinkedList<>(); 
		play.add("song1");
		play.add("song2");
		System.out.println(play);
		play.addFirst("song1");
		play.addLast("song2");
		System.out.println(play);
	}
}
