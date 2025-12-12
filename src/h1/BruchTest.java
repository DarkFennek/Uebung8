package h1;

public class BruchTest {
	public static void main(String[] args) {
		Bruch b1 = new Bruch(12, 45);
		Bruch b2 = new Bruch(15, 30);
		b1.shorten();
		b2.shorten();
		System.out.println(b1);
		System.out.println(b2);
		System.out.println(b1.hasSameValueAs(b2));
	}
}
