
public class VARIABLE {
	int S = 10;// instance
	static int num2 = 20;// static

	public static void main(String[] args) {
		VARIABLE V1 = new VARIABLE();
		double num = 7.5; // global
		System.out.println("IV:" + V1.S);
		System.out.println("SV:" + V1.num2);
		System.out.println("GV:" + num);

	}

}
