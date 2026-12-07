package p2.lab2.info6205;

public class SchoolKid {
	
	//Attributes for SchoolKid
	private String name;
	private int age;
	private String teacher;
	private String greeting;

	//Constructor 
	public SchoolKid(String name, int age, String teacher, String greeting) {
		// TODO Auto-generated constructor stub
		//Initializing variables
		this.name = name;
		this.age = age;
		this.teacher = teacher;
		this.greeting = greeting;
	}
	
	//Getter and Setter for attributes
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getTeacher() {
		return teacher;
	}

	public void setTeacher(String teacher) {
		this.teacher = teacher;
	}

	public String getGreeting() {
		return greeting;
	}

	public void setGreeting(String greeting) {
		this.greeting = greeting;
	}

	public void haveBirthday() {
		// TODO Auto-generated method stub
		this.age +=1 ;
	}

	public void changeTeacher(String Teacher) {
		// TODO Auto-generated method stub
		this.teacher = Teacher;
	}

	public void changeGreeting(String Greeting) {
		// TODO Auto-generated method stub
		this.greeting = Greeting;
		
	}
	
	public String toString() {
		return	"Name : " + this.name + "\nAge : " + this.age + "\nTeacher : " + this.teacher + "\nGreeting : " + this.greeting;
		
	}

}
