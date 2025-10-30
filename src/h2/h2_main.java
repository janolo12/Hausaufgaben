package h2;

public class h2_main {
	public static void main(String[] args) {

		int i = 19;
		int j = 18;
		int k = 26;
		int min = 1;
		int max = 1;

		if (i > j) {
			if (i > k) {
				max = i;
				if (k > j) {
					min = j;
				} else
					min = k;
			} else {
				max = k;
				min = j;
			}
		}
		if (i < j) {
			if (i < k) {
				min = i;
				if (k > j) {
					max = k;
				} else
					max = j;
			} else {
				max = j;
				min = k;
			}
		}

		System.out.println("minimum ist " + min);
		System.out.println("maximum ist " + max);
	}

}