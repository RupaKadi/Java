package Projectforpractice.Practicejavatest;

import java.util.HashSet;

public class Duplicatewords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int count;
		String s = "Big back bug a big bee back a bug big";
		String arr[] = s.toLowerCase().split(" ");
		for(int i=0;i<arr.length;i++)
		{
			count=1;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i].equalsIgnoreCase(arr[j]))
				{
					count++;
					arr[j]="0";
				}
			}
			if(count>1 && arr[i]!="0")
			{
				System.out.println(arr[i]+" "+count);
			}
			
		}
		
//		Method-2
		
		HashSet<String> s1 = new HashSet<String>();
		for(String s2: s1) {
			if(s1.add(s2)==false)
			{
				System.out.println(s2);
			}
		}
		
		
	}

}
