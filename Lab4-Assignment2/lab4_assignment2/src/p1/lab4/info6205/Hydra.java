package p1.lab4.info6205;

import java.io.*;
import java.util.*;

/**
 * Hydra is a program that will simulate the work done for a
 * computational task that can be broken down into smaller subtasks.
 */

public class Hydra {

    public static void main(String args[]) {
        BagInterface<Integer> headBag = null;
        BagInterface<String> workBag = null;

        int startingSize;

        System.out.println("Please enter the size of the initial head.");
        startingSize = getInt("   It should be an integer value greater than or equal to 1.");

        
        // ADD CODE HERE TO CREATE AND INITIALIZE THE TWO BAGS
        //First we will initialize the bags
        headBag = new ArrayBag<Integer>();
        workBag = new ArrayBag<String>();
        
        while(startingSize<1) {
        	startingSize = getInt("Size is less than 1. Value must be an integer value greater than or equal to 1.");
        }
        //Initial head size
        headBag.add(startingSize);
        
        System.out.println("The head bag is " + headBag);

        boolean noOverflow = true;

         //ADD CODE HERE TO DO THE SIMULATION
        //This loop will run till headBag is not empty and noOverflow remains true
        while(!headBag.isEmpty() && noOverflow) {
        	noOverflow = simulationStep(headBag,workBag);
        	System.out.println("The head bag is now " + headBag);
        	System.out.println("The work bag is now " + workBag);
        	
        }
        
        if (noOverflow) {
            System.out.println("The number of chops required is " + workBag.getCurrentSize());
        } else {
            System.out.println("Computation ended early with a bag overflow");
        }

    }

    /**
     * Take one head from the headBag bag.  If it is a final head, we are done with it.
     * Otherwise put in two heads that are one smaller.
     * Always put a chop into the work bag.
     *
     * @param  headBag   A bag holding the heads yet to be considered.
     * @param  workBag   A bag of chops.
     */

    public static boolean simulationStep(BagInterface<Integer> heads, BagInterface<String> work) {

    	// COMPLETE THIS METHOD
    	//This will remove one head from heads bag.Head is stored in currHead
    		int currHead = heads.remove();
        //Method add will return true if operation is successful and false if bag is full
    		boolean noWorkOverFlow = work.add("chop");
        //Here head is not final so instead of removing it we replace it with 2 smaller heads.
        	if (currHead > 1) {
        		for (int i = 0; i < 2; i ++) {
        			boolean noHeadOverFlow = heads.add(currHead - 1);
        			if(!noHeadOverFlow || !noWorkOverFlow) {
        				//if adding a head or adding a chop fails due to overflow then it will return false
        				return false;

        			}
        			
        		}
        	
        	}
    	
    	
    	
        boolean result = true;

        return result;
    }

    /**
     * Get an integer value.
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
