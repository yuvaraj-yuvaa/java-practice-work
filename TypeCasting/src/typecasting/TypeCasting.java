package typecasting;

public class TypeCasting {
	
	public static void main(String[] args) {
		int a = 10;
		double b = a;
		System.out.println("Widening casting: " + b);
		
		double c = 100.9999;
		int d = (int) c;
		
		System.out.println("Narrow casting: " + d);
	}
}
