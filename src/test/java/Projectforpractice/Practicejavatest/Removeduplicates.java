package Projectforpractice.Practicejavatest;

public class Removeduplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 int a[]= {1,54,23,43,23,54,67,76,67};
 
 int count=1;
 for(int i=0;i<a.length;i++)
 {
	 for(int j=i+1;j<a.length;j++) {
		 if(a[i]==a[j])
		 {
			count++;
			a[j]=0;
		 }
	 }
 }
 for(int k=0;k<a.length;k++)
 {
	 if(a[k]!=0)
	 {
		 System.out.println(a[k]);
	 }
 }
	}

}
