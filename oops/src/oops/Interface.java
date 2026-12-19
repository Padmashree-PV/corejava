package oops;
 interface Animal {
	 void sound();
	 void eat();
}
 class Dog implements Animal{
	 public void sound() {
		 System.out.println("dog barks");
	 }
	 public void eat() {
		 System.out.println("dog eats biriyani");
	 }
 }
public class display{
	 public static void main(String[] args) {
		 Dog d=new Dog();
		 d.sound();
		 d.eat();
	 }
 }
