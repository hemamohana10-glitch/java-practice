
public class task4 {

	public static void main(String[] args) {
		int digit[] = { 123, 125 };
		for (int digits : digit) {
			if (digits % 10 == 5) {
				System.out.println("yes");
			} else {
				System.out.println("no");
			}
		}

	}
}