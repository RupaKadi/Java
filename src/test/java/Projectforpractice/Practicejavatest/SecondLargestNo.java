package Projectforpractice.Practicejavatest;

public class SecondLargestNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,98,54,121,65,121,23,86,34,87,98};//work even if duplicate numbers are present in array
		int first=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>first)
			{
				first=a[i];
			}
			else if(a[i]>second && a[i]!=first)
			{
				second=a[i];
			}
		}
		System.out.println(first+","+second);
		
		}
	}

}
