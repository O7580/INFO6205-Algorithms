package p2.lab9.info6205;

/** 
 * This class implements the Towers of Hanoi problem by using
 * the iterative algorithm described in Chapter 14. Although 
 * the disks are numbered in our output, the disk moved is always
 * the topmost one.
 */

public class TowersOfHanoi {
	private Pole poleA;
	private Pole poleB;
	private Pole poleC;
	private int countDisks;	//Total amount of disks
	private int freq;		//used counter to keep track of move
   public TowersOfHanoi(int numDisks) {
   
      // ADD CODE HERE
	   this.countDisks = numDisks;
	   freq = 0;
	   poleA = new Pole(1, countDisks);		//origin pole 
	   poleB = new Pole(2);					//aux pole
	   poleC = new Pole(3);					//destination pole
   
   }

   /** Moves a disk from one pole to another.
      @param fromPole  The pole the disk is moving from.
      @param toPole    The pole the disk is moving to. */
   public void moveDisk(Pole fromPole, Pole toPole) {
      
	  // ADD CODE HERE
	   //get max value when or top disk from pole if the pole is empty
	   int PeakDisk = (fromPole.numberOfDisks==0)? Integer.MAX_VALUE : fromPole.topDisk();
	   int DestDisk = (toPole.numberOfDisks==0)? Integer.MAX_VALUE:toPole.topDisk();
	   
	   
	   //movement of small disk between poles
	   if(PeakDisk < DestDisk) {
		   int delDisk = fromPole.removeDisk();
		   toPole.addDisk(delDisk);
		   System.out.println("Move " + (++freq) + ":  disk " + delDisk + " from " + fromPole.num + " to " + toPole.num);
	   }
	   else
	   {
		   int delDisk = toPole.removeDisk();
		   fromPole.addDisk(delDisk);
		   System.out.println("Move " + (++freq) + ":  disk " + delDisk + " from " + toPole.num + " to " + fromPole.num);
	   }
   }

   public void alignDiskByAuxPoles(int countDisks, Pole origin, Pole terminus, Pole aaux) {
	   //one disk to move directly
	   if(countDisks == 1) {
		   moveDisk(origin , terminus);
	   }
	   else {
		   alignDiskByAuxPoles(countDisks - 1, origin , aaux, terminus);	//move n-1 disk to aux pole
		   moveDisk(origin, terminus);	//move bigger disk to dest pole
		   alignDiskByAuxPoles(countDisks - 1, aaux , terminus , origin);	//move n-1 disk from aux pole to dest pole
	   }
   }
   /** Begins the algorithm. */
   public void start() {
      
	  // ADD CODE HERE
	   
	   alignDiskByAuxPoles(countDisks, poleA, poleC, poleB);
   }

   // A private class to represent a pole with disks on it.
   private class Pole {
      private int num;
      private int numberOfDisks;
      private static final int MAX_DISKS = 64;
      private int[] disks = new int[MAX_DISKS];
      private Pole next;

      public Pole(int n) {
         num = n;
         numberOfDisks = 0;
      } 

      public Pole(int n, int numDisks) {
         num = n;
         for (int i = 0; i < numDisks; i++) {
            addDisk(numDisks - i);
         } // end for
      } 

      // Adds a disk to the pole.
      public void addDisk(int num) {
         disks[numberOfDisks] = num;
         numberOfDisks++;
      } 

      // Removes a disk form the pole and returns it.
      public int removeDisk() {
         int result = disks[numberOfDisks - 1];
         numberOfDisks--;
         return result;
      } 

      // Returns the top disk without removing it.
      public int topDisk() {
         int result = 9999;
         if (numberOfDisks > 0) {
            result = disks[numberOfDisks - 1];
         }
         
		 return result;
      } 
   } 

   public static void main(String[] args) {
	   
      System.out.println("To solve the Towers of Hanoi with 3 disks, make the following moves:");
      TowersOfHanoi tower = new TowersOfHanoi(3);
      tower.start();
      
      System.out.println("\nTo solve the Towers of Hanoi with 5 disks, make the following moves:");
      tower = new TowersOfHanoi(5);
      tower.start();

   } 
   
} // end TowersOfHanoi


