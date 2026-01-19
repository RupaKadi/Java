package Projectforpractice.Practicejavatest;

public class PalindromeNumber {

	public static void main(String[] args) {
		// Palindrome number,    count no. of digits,    sum of digits of a number   
int num=12321;
int num1=num;
int num2=num;
int temp=0;
int res=0;
int res1=0;
int temp1=0;
int sum=0;

while(num>0)
{
	res=num%10;
	temp=temp*10+res;
	num=num/10;
}
System.out.println(temp);

//count no. of digits in given number
int noofdigits=0;
while(num1>0)
{
	num1=num1/10;
	noofdigits++;
	
}
System.out.println(noofdigits);

//calculate sum of digits of a number
while(num2>0)
{
	res1=num2%10;
	sum=sum+res1;
	num2=num2/10;
}
System.out.println(sum);
	}

}
