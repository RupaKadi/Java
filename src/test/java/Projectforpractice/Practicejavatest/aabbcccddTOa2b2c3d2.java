package Projectforpractice.Practicejavatest;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class aabbcccddTOa2b2c3d2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "aabbcccdd";
		HashMap<Character, Integer> hm = new HashMap<Character, Integer>();
		int count=1;
		
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(!hm.containsKey(s.charAt(i)))
			{
				hm.put(c, count);
			}
			else
			{
				hm.put(c, hm.get(s.charAt(i))+1);
			}
		}
		
		Set<Entry<Character,Integer>> entrySet=hm.entrySet();
		
		for(Entry<Character,Integer> entry:entrySet)
		{
			System.out.print(entry.getKey()+""+entry.getValue());
		}
		
		for(char c1:hm.keySet())
		{
			System.out.print(c1+""+hm.get(c1));
		}
	}
}
