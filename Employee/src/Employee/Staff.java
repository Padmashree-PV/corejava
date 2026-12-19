package Employee;

public class Staff {
	String name;
	Staff(String name){
		this.name=name;
	}
	void display() {
		System.out.println(name);
	}
	public static void main(String[] args) {
		Staff e=new Staff("shree");
		e.display();
		Staff e1=new Staff("padma shree");
		e1.display();
	}
}
