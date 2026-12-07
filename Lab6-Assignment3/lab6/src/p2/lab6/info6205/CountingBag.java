package p2.lab6.info6205;

import org.w3c.dom.Node;

public class CountingBag<T> implements CountingBagInterface<T>{

	private final T[] bag;
	private Node topNode;
    private int numberOfEntries;
    private static final int DEFAULT_CAPACITY = 200;
    
    private boolean initialized = false;
    private static final int MAX_CAPACITY = 10000;
    
    public CountingBag() {
    	T[] tempBag = (T[]) new Object[DEFAULT_CAPACITY]; // This will create a new array of type T
        bag = tempBag;
        numberOfEntries = 0;//Here we do initialization bag which is empty
        initialized = true;
    }
	
	@Override
	public int getCurrentSize() {
		// TODO Auto-generated method stub
		//This function is used to return the size of the bag
		return numberOfEntries;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		//This function is used to check if the bag is empty
		return numberOfEntries == 0;
	}

	@Override
	public boolean add(T newEntry) {
		// TODO Auto-generated method stub
		//This method is used to add entries to the bag
		checkInitialization();
        boolean result = true;
        if (isArrayFull()) {
            result = false; //If the bag gets full here we cannot add any new entry
        } else { 
        	//will add new entry to the recent next index available
            bag[numberOfEntries] = newEntry;
            numberOfEntries++;
        } // end if
        return result;
	}

	private boolean isArrayFull() {
		// TODO Auto-generated method stub
		return numberOfEntries >= bag.length;
	}
	private void checkInitialization() {
		// TODO Auto-generated method stub
		if (!initialized)
            throw new SecurityException("ArrayBag object is not initialized properly.");
		
	}
	@Override
	//This method will remove a specific entry from a bag
	public boolean remove(T anEntry) {
		// TODO Auto-generated method stub
		checkInitialization();
        int index = getIndexOf(anEntry);
        T result = removeEntry(index);
        return anEntry.equals(result);
	}

	private T removeEntry(int index) {
		// TODO Auto-generated method stub
		T result = null;
        if (!isEmpty() && (index >= 0)) {
            result = bag[index];                   // entry to remove
            bag[index] = bag[numberOfEntries - 1]; // Replace entry with last entry
            bag[numberOfEntries - 1] = null;            // remove last entry
           numberOfEntries--;
         } // end if
        return result;
	}
	private int getIndexOf(T anEntry) {
		// TODO Auto-generated method stub
		int where = -1;
        boolean stillLooking = true;
        int index = 0;
        while ( stillLooking && (index < numberOfEntries)) {
            if (anEntry.equals(bag[index])) {
                stillLooking = false;
                where = index;
            } // end if
            index++;
        } // end for
        // Assertion: If where > -1, anEntry is in the array bag, and it
        // equals bag[where]; otherwise, anEntry is not in the array
        return where;
	}
	@Override
	public T remove() {
		// TODO Auto-generated method stub
		//This method will remove the occurance of unspecified entry in bag
		 checkInitialization();
	        T result = removeEntry(numberOfEntries - 1);

	        return result;
	}

	@Override
	public int getFrequencyOf(T anEntry) {
		//This method returns how many times a specific entry appears in a bag
		// TODO Auto-generated method stub
		checkInitialization();
        int counter = 0;
        for (int index = 0; index < numberOfEntries; index++) {
            if (anEntry.equals(bag[index])) {
                counter++;
            } // end if
        } // end for
        return counter;
	}

	@Override
	public boolean contains(T anEntry) {
		//This function is used to see what entries the bag consists of
		// TODO Auto-generated method stub
		checkInitialization();
        return getIndexOf(anEntry) > -1;
    } // end contains

    /** Removes all entries from this bag. */
    public void clear() {
        while (!isEmpty()) {
            remove();
        }
	}

	@Override
	//This method is used to display frequency of  distinct item in bag
	public void countAndDisplay() {
		// TODO Auto-generated method stub
		if(bag == null || this.isEmpty()) {
			System.out.println("[");
			System.out.println("]");
			return;
		}
		else {
			CountingBag<T> getCountBag = new CountingBag<T>();//Here we create a new bag
			
			System.out.println("[");
			for(int i=0; i<numberOfEntries;i++) {
				T obj = bag[i];
				//This loop only runs when the object is not been counted
				if(!getCountBag.contains(obj)) {
					getCountBag.add(obj);
					int occurance =  this.getFrequencyOf(obj);
					System.out.println(" " + obj + " " + occurance);
				}
			}
			System.out.println("]");
			getCountBag.clear();
			}
		}

}
