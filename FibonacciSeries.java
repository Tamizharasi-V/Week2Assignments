package week2.assignments;

public class FibonacciSeries {

	public static void main(String[] args) {
		
		int num = 8;
		int n1 = 0;
		int n2 = 1;
		System.out.println("Fibonacci Series of range : " +num);
		for ( int i = 0; i< num; i++)
		{
			System.out.println(n1);
			int n3 = n1 + n2;
			//swapping
			n1 = n2;
			n2 = n3;
		}

	}

}
