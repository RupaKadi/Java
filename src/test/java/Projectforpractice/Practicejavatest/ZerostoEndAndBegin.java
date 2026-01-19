package Projectforpractice.Practicejavatest;

public class ZerostoEndAndBegin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s="32400121200";
		
		//**********All zeros to end******************
		String res="";
		int count=0;
		
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(Character.isDigit(c) && c!='0')
			{
				res=res+c;
			}
		}
		int len=s.length()-res.length();
		//System.out.println(res);
		while(count<len)
		{
			res=res+'0';
			
			count++;
			
		}
		System.out.println(res);
		
		//*******All zeros to Beginning*************
		String s1="32400121200";
		String result="";
		String res1="";
		String res2="";
		for(int i=0;i<s1.length();i++)
		{
			char c1=s1.charAt(i);
			if(Character.isDigit(c1) && c1!='0')
			{
				res1=res1+c1;
			}
			else if(c1=='0')
			{
				res2=res2+c1;
			}
			}
		System.out.println(res2+res1);
	}

}
