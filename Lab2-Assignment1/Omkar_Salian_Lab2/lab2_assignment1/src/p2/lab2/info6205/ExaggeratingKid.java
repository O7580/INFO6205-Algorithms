package p2.lab2.info6205;

public class ExaggeratingKid extends SchoolKid {

	public ExaggeratingKid(String name, int age, String teacher, String greeting) {
		super(name, age, teacher, greeting);
		// TODO Auto-generated constructor stub
	}
	public int getAge() {
		return super.getAge() + 2;
	}
	
	public String getGreeting() {
		return super.getGreeting() + " " + "I am the best";
	}

}
