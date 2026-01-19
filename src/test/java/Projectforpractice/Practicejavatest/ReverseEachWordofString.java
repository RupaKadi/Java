package Projectforpractice.Practicejavatest;

public class ReverseEachWordofString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="Java is programming language";
String[] s1=s.split(" ");
String res="";
for(int i=0;i<s1.length;i++)
{
	res="";
	String word=s1[i];
	for(int j=word.length()-1;j>=0;j--)
	{
		res=res+word.charAt(j);
	}
	System.out.print(res+" ");
}

	}

}
