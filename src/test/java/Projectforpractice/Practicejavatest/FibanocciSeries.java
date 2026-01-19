package Projectforpractice.Practicejavatest;

public class FibanocciSeries {

	public static void main(String[] args) {
		// 0,1,1,2,3,5,8,13,21,34
		int num = 10;
		int a = 0;
		int b = 1;
		int sum = 0;
		for (int i = 0; i < num; i++) {
			System.out.print(a+" ");
			sum = a + b;
			a = b;
			b = sum;
		}
	}

}
