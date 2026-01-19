package Projectforpractice.Practicejavatest;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class FirstNonrepeatedChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1="Software Testing";
		String s=s1.toLowerCase().replaceAll(" ", "");
		char[] ch=s.toCharArray();
		Map<Character,Integer> hm=new LinkedHashMap<Character,Integer>();
		int count=1;
		
		for(int i=0;i<ch.length;i++)
		{
			char c=ch[i];
			if(!hm.containsKey(c))
			{
				hm.put(ch[i], count);
			}
			else
			{
				hm.put(ch[i], hm.get(ch[i])+1);
			}
		}
		
		Set<Entry<Character, Integer>> entrySet=hm.entrySet();
		for(Entry<Character, Integer> entry:entrySet)
		{
			if(entry.getValue()==1)
			{
				System.out.println("First non-repeated character is: "+entry.getKey()+" "+entry.getValue());
			break;
			}
			
		}
		
		
	}

}
