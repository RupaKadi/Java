package Projectforpractice.Practicejavatest;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class CommonElementsinTwoArrays {

	public static void main(String[] args) {

		int a[]= {1,2,4,2,6,4};
		int b[]= {2,6,8};
		Set<Integer> set1=new HashSet<Integer>();
		Set<Integer> commonele=new HashSet<Integer>();
		
		for(int num:a)
		{
			set1.add(num);
		
		}
		
		for(int num2:b)
		{
			if(set1.contains(num2))
			{
				commonele.add(num2);
			}
		}
		
		
		System.out.println(commonele);
for(Object e:set1)
{
	//System.out.println(e);
}

			}

		
	}


