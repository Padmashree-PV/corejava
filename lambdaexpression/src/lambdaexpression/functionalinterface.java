package lambdaexpression;
	interface Messages{
		void show();
	}
public class functionalinterface {
	public static void main(String[] args) {
		Messages m=new Messages() {
			public void show() {
				System.out.println("iam sanjana");
			}
		};
		m.show();
	}
}
