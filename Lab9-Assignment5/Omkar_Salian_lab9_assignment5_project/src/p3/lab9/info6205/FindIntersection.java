package p3.lab9.info6205;

import java.util.HashSet;

public class FindIntersection {

	public static Node findNode(Node headA, Node headB) {
		
		// ADD CODE HERE
		if(headB != null && headA != null) {
			HashSet<Node> oSet = new HashSet<>();
			while(headA != null) {
				oSet.add(headA);
				headA = headA.next;
			}
			
			while(headB.next!= null && headB != null ) {
				if(oSet.contains(headB.next) && oSet.contains(headB)) {
					return headB;
				}
				headB = headB.next;
			}
		}
		return null;
	}
}
