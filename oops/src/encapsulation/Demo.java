package encapsulation;
	class Student{
		private String name;
		private int age;
		Student (String name,int age){
			this.name=name;
			this.age=age;
		}
		String getName() {
			return name;
		}
		int getAge() {
			return age;
		}
	}
public class Demo {
	public static void main(String[] args) {
		Student s=new Student("padma shree",20);
		String f=s.getName()
	}
}
