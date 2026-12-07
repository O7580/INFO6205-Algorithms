package p1.lab7.info6205;

import java.util.*;

/**
 * StackSort is a program that will use two stacks to sort an array of integer values.
 */

public class StackSort {

    public static void main(String args[]) {

        int data[] = null;
        int result[] = null;

        Scanner input;
        input = new Scanner(System.in);

        System.out.println("This program sorts an array of integer values.");


        // Create an empty array of integers
        data = createArray(0, 1, 1);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

        // Create an array with one integer
        data = createArray(1, 0, 9);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

        // Create an array with two integers
        data = createArray(2, 0, 9);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

        // Create an array with 10 integers
        data = createArray(10, 0, 9999);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

        // Create an array with 20 integers
        data = createArray(20, 0, 9);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

        System.out.println("Please enter the number of values to sort");
        int size = getInt("   It should be an integer value greater than or equal to 1.");
        // Create an array of the given size

        data = createArray(size, 0, 99);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

    }


    /**
     * Use two stacks to sort the data in an array
     *
     * @param data An array of integer values to be sorted.
     * @return     An array of sorted integers. 
     */
    private static int[] doStackSort(int data[]) {

    	int result[] = new int[data.length];
    	
    	// ADD CODE HERE TO SORT THE ARRAY USING TWO STACKS
    	//Created stacks
    	VectorStack<Integer> lowVal = new  VectorStack<Integer>();
    	VectorStack<Integer> uppVal = new  VectorStack<Integer>();
    	
    	//for iterating through each element in an array
    	for (int i=0; i<data.length;i++) {
    		//If uppVal Stack is not empty and upper element of uppVal Stack is smaller that recent element then for maintaining a sorted order
    		//we pass the element from uppVal to lowVal stack
    		if(!uppVal.isEmpty() && uppVal.peek()< data[i]) {
    		while( !uppVal.isEmpty() && uppVal.peek()< data[i]) {
    				int topleadElement = uppVal.pop();//Pop the element
    				lowVal.push(topleadElement);//pushing the element
    				}
    				uppVal.push(data[i]);//Pushing recent element into uppVal
    		}
    		//if lowVal is not empty and element of lowVal is bigger than the recent element then for maintaining sorted order 
    		//we pass the elements from lowVal to uppVal.
    		else if(!lowVal.isEmpty() && lowVal.peek() > data[i]){
    		while(!lowVal.isEmpty() && lowVal.peek() > data[i]) {
    			int lowValElement = lowVal.pop();//Pop the element
    			uppVal.push(lowValElement);//Push the element
    		}
    		uppVal.push(data[i]);//Push the recent element
    	}
    		//In case where both condtn may fail then pushing the element to uppVal
    		else {
    			uppVal.push(data[i]);
    		}
    		//Printing of Stack
    		System.out.println("State of the stack is " + lowVal.toString() + " " + uppVal.toString());
    	 
    	}
    	//The way to do final sorting of the elements in array
    	int outcome = result.length - 1;
    	while(!uppVal.isEmpty()) {
    		int topleadElement = uppVal.pop();
    		lowVal.push(topleadElement);
    	}
    	//Now here we take the sorted elements from lowVal into outcome array
    	while(!lowVal.isEmpty()) {
    		result[outcome--] = lowVal.pop();
    	}
        return result;

    }

    /**
     * Load an array with data values
     *
     * @param size The number of data values to generate and place in the array.
     * @param min The minimum value to generate.
     * @param max The maximum value to generate.
     * @return     An array of randomly generated integers. 
     */
    private static int[] createArray(int size, int min, int max) {

        Random generator = new Random();

        // If we get a negative size, just make the size 1
        if (size < 0) {
            size = 1;
        }
        // We need max > min for the random number generator to be happy

        if (max <= min) {
            max = min + 1;
        }

        int[] data = new int[size];

        for (int i = 0; i < size; i++) {
            data[i] = min + generator.nextInt(max - min);
        }

        return data;
    }

    /**
     * Create a string with the data values from an array
     *
     * @param data An array of integer values.
     * @return A string representation of the array.
     */
    private static String representationOfArray(int data[]) {
        String result = new String("< ");
        for (int i = 0; i < data.length; i++) {
            result += data[i] + " ";
        }
        result += ">";

        return result;
    }

    /**
     * Get an integer value
     *
     * @return     An integer. 
     */
    private static int getInt(String rangePrompt) {
        Scanner input;
        int result = 10;        //default value is 10
        try {
            input = new Scanner(System.in);
            System.out.println(rangePrompt);
            result = input.nextInt();

        } catch (NumberFormatException e) {
            System.out.println("Could not convert input to an integer");
            System.out.println(e.getMessage());
            System.out.println("Will use 10 as the default value");
        } catch (Exception e) {
            System.out.println("There was an error with System.in");
            System.out.println(e.getMessage());
            System.out.println("Will use 10 as the default value");
        }
        return result;

    }
}
