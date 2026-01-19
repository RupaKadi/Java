package Projectforpractice.Practicejavatest;

import java.util.Arrays;

public class AllzerostoEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 1, 4, 2, 5, 0, 3, 6, 0, 1, 0 };

		int count = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] != 0) {
				a[count] = a[i];
				count++;
			}

		}
		while (count < a.length) {
			a[count] = 0;
			count++;
		}

		for (int j = 0; j < a.length; j++) {
			System.out.println(a[j]);
		}
	}
}
