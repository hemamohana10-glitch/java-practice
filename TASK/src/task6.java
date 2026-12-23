
public class task6 {

	public static void main(String[] args) {
		/*char ch = 'B';
		int n = 10;
		System.out.println(Character.isLetter(ch));
		System.out.println(Character.isLetter(n));*/
		char ch = '&';
		if(!Character.isLetterOrDigit(ch)) {
			System.out.println("IT IS A SPECIAL CHARACTER");
		}
		else {
			System.out.println("IT IS A NOT SPECIAL CHARACTER");
			
		}
	}

}
