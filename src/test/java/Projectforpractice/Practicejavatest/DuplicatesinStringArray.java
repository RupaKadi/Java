package Projectforpractice.Practicejavatest;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicatesinStringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] s= {"Amazon","GCP","Flipkart","GCP","Myntra","Flipkart","Azure","Amazon"};

//************brute force*********************
		for(int i=0;i<s.length;i++)
		{
			for(int j=i+1;j<s.length;j++)
			{
				if(s[i].equalsIgnoreCase(s[j]))
				{
					System.out.println(s[i]);
				}
			}
		}
		
		
//***********HashSet**********************
		Set<String> data=new HashSet<String>();
		for(String e:s)
		{
			if(data.add(e)==false)
			{
				System.out.println(e);
			}
		}
		
//*********HashMap*******************
		Map<String,Integer> hm=new HashMap<String,Integer>();
		for(String st:s)
		{
			if(!hm.containsKey(st))
			{
				hm.put(st, 1);
			}
			else
			{
				hm.put(st, hm.get(st)+1);
			}
		}
		
		Set<Entry<String,Integer>> entrySet=hm.entrySet();
		for(Entry<String,Integer> entry:entrySet)
		{
			if(entry.getValue()>1)
			{
				System.out.println(entry.getKey());
			}
		}
		
//*************Streams********************
		Set<String> dataSet=new HashSet<String>();
	
		Set<String> dupSet=Arrays.asList(s).stream().filter(c->!dataSet.add(c)).collect(Collectors.toSet());
		System.out.println(dupSet);
	}

}
