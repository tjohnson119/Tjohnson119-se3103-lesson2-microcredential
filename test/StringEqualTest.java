package test;

public class StringEqualTest {

	public static void main(String[] args) {
		String x = new String("hello"); // x ="hello"
		String y = new String("hello"); // y = "hello"
		System.out.println("x == y: " + (x == y)); // false
		System.out.println("x.equals(y): " + x.equals(y)); // true

		String a = "hello world";
		String b = "hello world";
		System.out.println("a == b: " + (a == b)); // true
		System.out.println("a.equals(b): " + a.equals(b)); // true

		String c = "hello";
		c = c + "world"; // c = "hello world"
		System.out.println("b == c: " + (b == c)); // false
		System.out.println("b.equals(c): " + b.equals(c)); // true

	}
	
}
