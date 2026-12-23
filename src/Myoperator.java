public class Myoperator {
	public static void main(String[] args) {
		int a = 3;
		int b = 5;
		//Bitwise AND
		System.out.println("A & B =" + (a&b));
		//Bitwise OR
		System.out.println("A | B =" + (a|b));
		//Bitwise NOR
		System.out.println("A ^ B =" + (a^b));
		System.out.println("b = b*b++ = "+ (b = b*b++));
	}
}
