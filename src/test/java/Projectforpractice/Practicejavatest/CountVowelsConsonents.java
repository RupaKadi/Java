package Projectforpractice.Practicejavatest;

public class CountVowelsConsonents {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  String s="Automation";
  String s1=s.toLowerCase();
  int vowels=0;
  int consonents=0;
  
  for(char c:s1.toCharArray())
  {
	  if(c>='a' && c<='z')
	  {
		if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
		{
			vowels++;
		}
		else
		{
			consonents++;
		}
	  }
	  
	  
  }
  System.out.println("vowels: "+vowels);
  System.out.println("consonents: "+consonents);
	}

}
