package Projectforpractice.Practicejavatest;

public class LargestNoinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int a[]= {1,43,54,121,65,23,86,34,87,98};
     int max=a[0];
     for(int i=0;i<a.length;i++)
     {
    	 if(a[i]>max)
    	 {
    		 max=a[i];
    	 }
     }
     System.out.println(max);
	}

}
