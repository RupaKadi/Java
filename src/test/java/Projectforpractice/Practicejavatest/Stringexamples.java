package Projectforpractice.Practicejavatest;

public class Stringexamples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="Hello";
String s1="World";

String s2=s+s1;
String s3=s.replaceAll(s2, "\\s");
String s4="";
System.out.println(s2+"   "+s3);
System.out.println(s3.length());

for(int i=s.length()-1;i>=0;i--)
{
	s4=s4+s.charAt(i);
}
System.out.println(s4);
	}

}
