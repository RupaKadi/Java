package Projectforpractice.Practicejavatest;

public class WiproInterviewques {

	public static void main(String[] args) {

		//find multiplication of all digits in given string
		
		int temp=0;
		int temp1=1;
		String s="abc32jr2e45";
		String res=s.replaceAll("[a-zA-Z]", "");  //removing alphabets
		//System.out.println(res);
		int num=Integer.parseInt(res);
		while(num>0)
		{
		temp=num%10;
		temp1=temp1*temp;
		num=num/10;
		}
		System.out.println("Multiplication of all digits in given string: "+temp1);
	}

}
