package Parent;
int a;
void display() {
	System.out.println(a);
}
class Dog extends Animal{
	int b;
	void show() {
		System.out.println(b);
	}
	class Cat extends Animal{
		int c;
		void display1() {
			System.out.println(c);
		}
