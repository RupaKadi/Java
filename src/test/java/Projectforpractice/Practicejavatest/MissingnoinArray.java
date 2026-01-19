package Projectforpractice.Practicejavatest;

public class MissingnoinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 1, 2, 4, 5, 6, 7 };
		int n = a[a.length - 1];
		int total = n * (n + 1) / 2;
		int sum = 0;
		int missingno;
		for (int i = 0; i < a.length; i++) {
			sum = sum + a[i];
		}
		missingno = total - sum;
		System.out.println(missingno);

	}

}
