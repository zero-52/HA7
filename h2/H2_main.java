package h2;

import java.util.Arrays;

public class H2_main {
	public static void main(String[] args) {
		
		int [] a = {2,7,1,9};
		int [] b = {5,6,7};
		int [] result = change(a, b , 2, 4);
	System.out.println("change ( [2,7,1,9], [5,6.7], 2, 4) = " + Arrays.toString(result));
	
		}

	public static int[] change (int [] a, int [] b, int start, int end) {
		if (end > start) {
			
			if (Arrays.compare(a,b) != 0) {
				return Arrays.copyOfRange(a, 0, a.length);
			}
			
			else {
				Arrays.sort(a);
				return Arrays.copyOfRange(a, start, end);
				}
		}
		
		else { 
			return new int [0];
		}
	
	}	

	
}
