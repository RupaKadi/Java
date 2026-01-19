package Projectforpractice.Practicejavatest;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   int num=9474;
   int num1=num;
   double res=0;
   int temp=0;
   int givennum=num;
   int temp1=0;
   
   //first count no. of digits in given number
   while(num!=0)
   {
	   num=num/10;
	   temp1++;
	   
   }
   System.out.println(temp1);
  
   while(givennum>0)
   {
	  temp=givennum%10;
	  res=res+Math.pow(temp, temp1);    //to calculate power of number use Math.pow
	 
	  givennum=givennum/10;
	  
   }
   System.out.println(res);
   if(num1==res)
	{
		System.out.println("Armstrong number");
	}
   else
   {
	   System.out.println("Not Armstrong number");
   }

	}
	
	
}
