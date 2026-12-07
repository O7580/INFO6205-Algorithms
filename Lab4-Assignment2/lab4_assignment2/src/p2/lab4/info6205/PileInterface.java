package p2.lab4.info6205;

public interface PileInterface<T> {

	/** Sees whether this bag is empty.
     * @return True if the bag is empty, or false if not. 
     */
    public boolean isEmpty();
    
    /** Adds a new entry to this bag.
     * @param newEntry The object to be added as a new entry.
     * @return True if the addition is successful, or false if not. 
     */
    public boolean add(T newEntry);
    
    /** Removes one unspecified entry from this bag, if possible.
     * @return Either the removed entry, if the removal was successful, or null. 
     */
    public T remove();
    
    /** Removes all entries from this bag. */
    public void clear();

	public String getTopBook();

}
