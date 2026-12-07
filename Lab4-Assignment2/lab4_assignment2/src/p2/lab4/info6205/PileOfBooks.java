package p2.lab4.info6205;

public class PileOfBooks<T> implements PileInterface<T> {


	    private final T[] bag;
	    private int numberOfEntries;
	    private static final int DEFAULT_CAPACITY = 25;
	    
	    private boolean initialized = false;
	    private static final int MAX_CAPACITY = 10000;

	    /** Creates an empty bag whose initial capacity is 25. */
	    public PileOfBooks() {
	        this(DEFAULT_CAPACITY);
	    } // end default constructor

	    /**
	     * Creates an empty bag having a given initial capacity.
	     * @param desiredCapacity The integer capacity desired.
	     */
	    public PileOfBooks(int desiredCapacity) {
	        if (desiredCapacity <= MAX_CAPACITY) {

	            // The cast is safe because the new array contains null entries.
	            @SuppressWarnings("unchecked")
	            T[] tempBag = (T[]) new Object[desiredCapacity]; // Unchecked cast
	            bag = tempBag;
	            numberOfEntries = 0;
	            initialized = true;
	        }
	        else
	            throw new IllegalStateException("Attempt to create a bag " +
	                                            "whose capacity exceeds " +
	                                            "allowed maximum.");
	    } // end constructor

	    /** Adds a new entry to this bag.
	     * @param newEntry The object to be added as a new entry.
	     * @return True if the addition is successful, or false if not. 
	     */
	    public boolean add(T newEntry) {
	        checkInitialization();
	        boolean result = true;
	        if (isArrayFull()) {
	            result = false;
	        } else { // Assertion: result is true here
	            bag[numberOfEntries] = newEntry;
	            numberOfEntries++;
	        } // end if
	        return result;
	    } // end add

	    private boolean isArrayFull() {
			// TODO Auto-generated method stub
	    	return numberOfEntries >= bag.length;
		}

		/** Throws an exception if this object is not initialized.
	     */
	    private void checkInitialization()
	    {
	        if (!initialized)
	             throw new SecurityException("ArrayBag object is not initialized properly.");
	    }
	    
	   



	    /** Sees whether this bag is empty.
	     * @return True if the bag is empty, or false if not. 
	     */
	    public boolean isEmpty() {
	        return numberOfEntries == 0;
	    } // end isEmpty





	    /** Removes all entries from this bag. */
	    public void clear() {
	        while (!isEmpty()) {
	            remove();
	        }
	    } // end clear

	    /** Removes one unspecified entry from this bag, if possible.
	     * @return Either the removed entry, if the removal was successful, or null if otherwise. 
	     */
	    public T remove() {
	        checkInitialization();
	        T result = removeEntry(numberOfEntries - 1);

	        return result;
	    } // end remove



	    /** Removes and returns the entry at a given array index within the array bag.
	     * If no such entry exists, returns null.
	     * Preconditions: 0 <= givenIndex < numberOfEntries;
	     *                  checkInitialization has been called.
	     */
	    private T removeEntry(int givenIndex) {
	        T result = null;
	        if (!isEmpty() && (givenIndex >= 0)) {
	            result = bag[givenIndex];                   // entry to remove
	            bag[givenIndex] = bag[numberOfEntries - 1]; // Replace entry with last entry
	            bag[numberOfEntries - 1] = null;            // remove last entry
	           numberOfEntries--;
	         } // end if
	        return result;
	    } // end removeEntry


	    
	    
	    /** Override the toString() method so that we get a more useful display of
	     *  the contents in the bag.
	     * @return a string representation of the contents of the bag 
	     */
	    public String toString() {
	        String result = "Bag[ ";
	        for (int index = 0; index < numberOfEntries; index++) {
	            result += bag[index] + " ";
	        } // end for
	        result += "]";
	        return result;
	    } // end toString

		@Override
		public String getTopBook() {
			// TODO Auto-generated method stub
			checkInitialization();
			//If there are any books in pile
			if (numberOfEntries > 0) {
				//Retrieve and return the last added book
				String result = (String) bag[numberOfEntries - 1];
				return result;
			}
			else {
				//Returns empty string if pile is empty
				return "";
			}
			
			
		}

	} // end ArrayBag


	

