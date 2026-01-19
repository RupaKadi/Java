package Projectforpractice.Practicejavatest;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="racecar";
String res="";
for(int i=s.length()-1;i>=0;i--)
{
	res=res+s.charAt(i);
}
if(res.equalsIgnoreCase(s))
{
	System.out.println("String is palindrome");
}
else
{
	System.out.println("String is not a palindrome");
}
	}

}
