package oops;
	abstract class Animal{
		abstract void sound();
		void eat() {
			System.out.println("animal is eating");
		}
	}
	class dog extends Animal{
		void sound() {
			System.out.println("dog barks");
		}
	}
	class cat extends Animal{
		void sound() {
			System.out.println("cat meows");
		}
	}
public class Abstraction {
	public static void main(String[] args) {
		dog d=new dog();
		d.sound();
		d.eat();
		cat c=new cat();
		c.sound();
	}
}
