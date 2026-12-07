package p1.lab9.info6205;

public class TileArrangements {
    
	public static long countValidArrangements(int n) { 
        
		// ADD CODE HERE
		long [] oDArray = new long[n+1]; // Array to store results
		
		if(n == 0) {	//when n is 0 then there is 1 valid arg
			return 1;
		}
		else if(n==1) {	//when n is 1 then there are 2 valid args
			return 2;
		}
		else {
			// Initialization of base values 
			oDArray[0] = 1;
			oDArray[1] = 2;
			
			//For each i total args  are sum of args
			for(int i =2; i<=n; i++) {
				oDArray[i] = oDArray[i -1] + oDArray[i-2];
			}
		}
    	return oDArray[n]; // Result for n
    
    }

    public static void main(String[] args) {
    	
    	// Test cases
        int[] testCases = {0, 1, 2, 3, 4, 5, 10, 20, 30, 40, 50};
        
        // Record start time
        long startTime = System.nanoTime();
        
        for (int n : testCases) {
            System.out.println("The total number of valid tile arrangements for n = " + n + " is: " + countValidArrangements(n));
        }
        
        // Record end time
        long endTime = System.nanoTime();
        
        // Calculate elapsed time in milliseconds
        long duration = (endTime - startTime) / 1_000_000;
        
        // Print the result and time taken
        System.out.println(" Time taken: " + duration + " ms");
    
    }

}
