package Projectforpractice.Practicejavatest;

public class SortingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {6,5,2,7,3,8,4};
		int count=0;
		
		for(int i=0;i<a.length;i++)
		{
			int min_index=i;
			for(int j=i+1;j<a.length;j++)
			{
				if(a[j]<a[min_index])
				{
					min_index=j;
					
				}
			}
			//swap number at min_index with first number
			int temp=a[min_index];
			a[min_index]=a[i];
			a[i]=temp;
		}
		for(int k:a)
		{
		System.out.println(k);
		}
		
	}

}
