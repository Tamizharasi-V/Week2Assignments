package week2.assignments;

public class PrintAllPrime {
	public static boolean isPrime(int num)
	{
		boolean isPrime = true;
		if (num<=1)
		{
			isPrime = false;
		}
		else
		{
			for(int i=2; i<num; i++)
			{
				if (num%i==0)
				{
					isPrime=false;
					break;
				}
			}
		}
		return isPrime;
	}
	
	public static void main(String[] args) {
		System.out.println("Prime numbers from 1 to 100 are: ");
		
		for ( int num = 2; num<=100; num++)
		{
			if(isPrime(num))
			{
				System.out.println(num);
			}
		}
	
	}

}
