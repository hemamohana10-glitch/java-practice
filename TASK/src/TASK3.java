
public class TASK3 {

	public static void main(String[] args) {
		int number[] = { 10, 12, 23, 13 };
		for (int numbers : number) {
			if (numbers % 2 == 0) {
				System.out.println("It is a even number");
			} else {
				System.out.println("It is a odd number");
			}
		}
	}
}
