package model;

public class Student {
	private String name;
    private int age;
    private int marks;
    private String department;
    
    
	public Student(String name, int age, int marks, String department) {
		super();
		this.name = name;
		this.age = age;
		this.marks = marks;
		this.department = department;
	}
	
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
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Student | name=" + name + " | age=" + age + " | marks=" + marks + " | department=" + department + " |";
	}
}
