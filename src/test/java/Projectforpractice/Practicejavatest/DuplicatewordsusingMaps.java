package Projectforpractice.Practicejavatest;

import java.util.HashMap;

public class DuplicatewordsusingMaps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Java program learning java program new to java learning program";
		HashMap<String, Integer> hm = new HashMap<String, Integer>();
		
		Integer count=1;
		String[] arr=s.toLowerCase().split(" ");
		
		for(int i=0;i<arr.length;i++)
		{
			if(!hm.containsKey(arr[i]))
			{
				hm.put(arr[i], count);
			}
			else
			{
				hm.put(arr[i], hm.get(arr[i])+1);
			}
		}
		for(String x:hm.keySet())
		{
			System.out.println("The countof word "+x+":"+hm.get(x));
		}
		
	}

}
