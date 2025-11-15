package week2.assignments;

import java.util.Arrays;

public class FindMissingElement {

	public static void main(String[] args) {
		int[] a = {1, 4,3,2,8,6, 7};
		Arrays.sort(a);
		
		for (int i = 1; i <a.length; i++)
		{
			for ( int j = a[i-1] + 1; j<a[i]; j++)
			{
				System.out.println(j + " ");
			}
		}

	}

}
