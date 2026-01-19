package Projectforpractice.Practicejavatest;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class DuplicateCharacofString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="Learn java programming";
	    String s1=s.replaceAll("\\s", "");
		char[] c=s1.toCharArray();
		HashMap<Character,Integer> hm=new HashMap<Character,Integer>();
		int count=1;
		for(int i=0;i<c.length;i++)
		{
			if(!hm.containsKey(c[i]))
			{
				hm.put(c[i], count);
			}
			else
			{
				hm.put(c[i], hm.get(c[i])+1);
			}
		}
		
		//method-1==for printing
		Set<Entry<Character,Integer>> entrySet=hm.entrySet();
		for(Entry<Character,Integer> entry:entrySet)
		{
			if(entry.getValue()>1)
			{
				System.out.println(entry.getKey()+" : "+entry.getValue());
			}
		}
		
		//method-2==for printing
		for(char c1:hm.keySet())
		{
			
			System.out.println("No. of letters "+c1+" : "+hm.get(c1));
			/*if(hm.get(c1)==1)
			{
			System.out.println("Unique characters are:"+c1);  //to print unique characters 
			}*/
		}
	}

}
