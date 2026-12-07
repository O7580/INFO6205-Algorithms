package p2.lab7.info6205;

import java.util.Stack;

public class FindMinInStack {

	public static void main(String[] args) {
		
		// ADD CODE HERE
		MyStackWithMin smallStack = new MyStackWithMin();//Instance of MyStackWithMin
		System.out.println("This program shows min value in Stack");
		System.out.println(" ");
		System.out.println("Initial State:");//Showing initial state of stack
		System.out.println("State of stack is " + smallStack.toString());
		System.out.println(" ");
		
		//pushing the elements in stack
		smallStack.push(5);
		smallStack.push(6);
		smallStack.push(3);
		smallStack.push(7);
		
		//performing pop operations
		smallStack.pop();
		smallStack.pop();
		
		System.out.println("State of stack is " + smallStack.toString());
		System.out.println("Min is " +  smallStack.min());
		System.out.println(" ");
		
		//pushing more elements to stack
		smallStack.push(1);
		smallStack.push(2);
		smallStack.push(1);
		smallStack.pop();
		smallStack.push(4);
		
		System.out.println("State of stack is " + smallStack.toString());
		System.out.println("Min is " +  smallStack.min());
	}
	
	/**
	 * Create a new class to extend Stack class for saving objects
	 */
	static class MyStackWithMin extends Stack<Integer>{
		
		// ADD CODE HERE
		private Stack<Integer> lowStack;//Used to keep track of minimum values
		private int smallestVal; // variable for keeping smallest value
		
		//Creating a constructor
		public MyStackWithMin() {
			lowStack = new Stack<>();
		}
		
		//For pushing a value to stack and if value is smaller or equal recent small value 
		//then we push it to lowStack as well
		public Integer push(int para) {
			if (lowStack.isEmpty() || para <= smallestVal ) {
				lowStack.push(para);
				smallestVal = para;
			}
			return super.push(para);
		}
		
		//Popping out the topmost value from stack 
		//Incase popped value is recent small value  remove it from lowStack as well
		public Integer pop() {
			Integer para = super.pop();
			if(para.equals(lowStack.peek())) {
				lowStack.pop();
				if(!lowStack.isEmpty()) {
					smallestVal = lowStack.peek();
				}
			}
			return para;
		}
		
		//Method for getting minimum value from stack
		public Integer min() {
			if(lowStack.isEmpty()) {
				throw new IllegalStateException("Stack is Empty");
			}
			return smallestVal;
		}
		
		//Override 
		public String toString() {
			String outcome = "Stack [ ";
			//Iterating through values in stack and appending them
			for(int index = 0; index < super.size(); index++)
			{
				outcome += super.get(index) + " ";
			}
			//Appending closing bracket 
			outcome += "]*Top*";
			return outcome;
		}
		
	}
	
	
}
