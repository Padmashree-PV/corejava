package oops;

public class Class{
	void run() {
		System.out.println("running");
	}
	class B extends Class{
		void stop() {
			System.out.println("stopped");
		}
	}
	public class demo1{
		public void main(String[] args) {
			B b=new B();
			b.run();
			b.stop();
		}
	}
}
