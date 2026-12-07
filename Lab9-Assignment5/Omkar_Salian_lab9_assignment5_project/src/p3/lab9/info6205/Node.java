/*
 * DO NOT MODIFY THIS CLASS
 */

package p3.lab9.info6205;

public class Node {
	int value;
	Node next;
	
	Node(){
		value = -1;
		this.next = null;
	}
	
	Node(int value){
		this.value = value;
		next = null;
	}
	
	Node(int value, Node next){
		this.value = value;
		this.next = next;
	}
}
