package Projectforpractice.Practicejavatest;

public class Subbu123raj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Subbu123raj";
		String ch="";
		String num="";
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(Character.isLetter(c))
			{
				ch=ch+c;
			}
			else if(Character.isDigit(c))
			{
				num=num+c;
			}
		}
		System.out.println(ch);
		System.out.println(num);

	}

}
