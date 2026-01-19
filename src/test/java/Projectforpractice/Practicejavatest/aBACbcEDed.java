package Projectforpractice.Practicejavatest;

public class aBACbcEDed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "aBACbcEDed";
		String lower = "";
		String upper = "";
		
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
		if(Character.isLowerCase(ch))   //to check if character is lower or uppper. Use "Character.isLowerCase"
		{
			lower=lower+ch;
		}
		else
		{
			upper=upper+ch;
		}
		}
		System.out.println(lower);
		System.out.println(upper);
	}

}
