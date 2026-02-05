package operators;

public class Operators {

	public static void main(String[] args) {
		int a = 10, b = 5, c= 1;
		int d = 0010, e = 0011;
		
		boolean x = true;
		boolean y = false;
		
		System.out.println("Arithmatic: " + (a+b));
		System.out.println("Assignment: " + (a = b));
		System.out.println("Relational: " + (a == b));
		System.out.println("Logical: " + (x && y));
		System.out.println("Unary: " + (a++) + " "+ (a--) + " "+ (--a) + " "+ (++a));
		System.out.println("Bitwise: " + (b & c));
		System.out.println("Shift: " + (d >> e));
		
		
		

	}

}
