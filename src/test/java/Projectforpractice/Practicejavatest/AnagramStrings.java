package Projectforpractice.Practicejavatest;

import java.util.Arrays;

public class AnagramStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1="Listen";
		String s2="Silent";
		
		if(s1.length()!=s2.length())
		{
			System.out.println("Not anagrams");
		}		
		else
		{
		char[] c1=s1.toLowerCase().toCharArray();
		char[] c2=s2.toLowerCase().toCharArray();
		
		Arrays.sort(c1);
		Arrays.sort(c2);
		
		
		Boolean match=Arrays.equals(c1, c2);
		System.out.println(match);
		}
		
	}

}
