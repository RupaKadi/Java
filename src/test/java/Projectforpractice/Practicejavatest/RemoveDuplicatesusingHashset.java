package Projectforpractice.Practicejavatest;

import java.util.HashSet;

public class RemoveDuplicatesusingHashset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = { 1, 1, 5, 4, 7, 6, 3, 8, 8, 6 };
		HashSet<Integer> hs = new HashSet<Integer>();
		for (Integer num : a) {
			hs.add(num);
		}
		System.out.println(hs);
	}

}
