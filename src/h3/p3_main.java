package h3;

public class p3_main {
	public static void main(String[] args) {
		int i = 140;
		int j = 150;
		int k = 23;

		boolean A = false; // Ausdruck 1
		boolean B = false; // Ausdruck 2
		boolean C = false; // Ausdruck 3

		k = -10;

		if (i > j) {
			A = true;

		}
		if (i > 200) {
			B = true;

		}
		if (j > 100) {
			C = true;
		}
		if (A == true) {
			if (B == false) {
				if (C == false) {
					k = 1;
				}
			} else if (C == false) {
				k = 2;
			} else {
				k = 3;
			}
		}
		if (A == false)
			if (B == false) {
				if (C == false) {
					k = 4;
				}

			}
		System.out.println(k);
		System.out.println("Ausdruck 1 ist " + A);
		System.out.println("Ausdruck 2 ist " + B);
		System.out.println("Ausdruck 3 ist " + C);
	}
}