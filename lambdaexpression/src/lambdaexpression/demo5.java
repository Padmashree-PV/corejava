package lambdaexpression;
	interface Calculators{
		int multiply(int a,int b);
		}
public class demo5 {
	public static void main(String[] args) {
		Calculators c=(a,b)-> a*b;
		System.out.println(c.multiply(10,10));
	}
}
