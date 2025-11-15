package week2.assignments;

public class Palindrome {

	public static void main(String[] args) {
		int input = 121;
		int output = 0;
		int original = input;
		while(input>0)
		{
			int digit = input % 10;
			output = output*10 + digit;
			input = input /10;
		}
		
		if (original == output)
		{
			System.out.println( original + " is a Palindrome");
		}
		else
		{
			System.out.println(original + " is not a Palindrome");
		}

	}

}
