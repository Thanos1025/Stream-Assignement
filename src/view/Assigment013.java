package view;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import util.Input;
import util.PrintTable;

import model.Student;

public class Assigment013 {
	static Input input = new Input();
	static PrintTable printTable = new PrintTable();
	static int skip2Ind = 0;
	static int get3Ind = 0;
	static int cseStudents = 0;
	static int itStudents = 0;
	static int mechStudents = 0;
	static int eeeStudents = 0;

	public static boolean startsWithA(String name) {
		return name.startsWith("A");
	}
	
	public static boolean skipFirstTwo(int num) {
		skip2Ind++;
		return skip2Ind>2;
	}
	
	public static boolean getFirstThree(int num) {
		get3Ind++;
		return get3Ind<=3;
	}
	
	public static String getStudentName(Student student) {
		return student.getName();
	}
	
	public static void countStudentInEachDep(Student student) {
		switch(student.getDepartment()) {
		case "CSE":
			cseStudents++;
			break;
		case "IT":
			itStudents++;
			break;
		case "MECH":
			mechStudents++;
			break;
		case "EEE":
			eeeStudents++;
			break;
		}
	}

	public static int countVowelsIterative(String str) {
        int count = 0;
        // Convert the string to lower case to check only for 'a', 'e', 'i', 'o', 'u'
        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

	public static void main(String[] args) {
		List<String> names = List.of("Arun", "Anita", "Bala", "Anitha", "Deepak", "Asha");
		List<Integer> numbers = List.of(10, 15, 20, 25, 30, 35, 40);

		List<Student> students = List.of(new Student("Arun", 21, 85, "CSE"), new Student("Anita", 22, 90, "IT"),
				new Student("Bala", 20, 72, "EEE"), new Student("Anitha", 21, 88, "CSE"),
				new Student("Deepak", 23, 65, "MECH"), new Student("Asha", 22, 91, "IT"));

		while (true) {
			List<String> headers = new LinkedList<String>();
			List<String> rows = new LinkedList<String>();
			headers.add("Options");
			rows.add("1. Create a map from names where  key = name, value = number of vowels.");
			rows.add("2. Find the total number of characters in all names.");
			rows.add("3. From names, filter names starting with 'A' → map to length → find average.");
			rows.add("4. From numbers list, Skip the first 2 numbers and collect the rest.");
			rows.add("5. Limit the stream to first 3 numbers and find their sum.");
			rows.add("6. Collect all student names into a list.");
			rows.add("7. Count students in each department.");
			rows.add("8. Sort students by department, then by marks.");
			rows.add("9. Find the youngest student in each department.");
			rows.add("10. Find the department with highest average marks.");			

			printTable.printBox(headers, rows);

			int option = input.nextInt("Enter your options: ");
			switch (option) {
			case 1 -> {
				Map<String, Integer> nameWithVowels =names.stream().collect(Collectors.toMap(name -> name,name -> countVowelsIterative(name)));
				System.out.println(nameWithVowels.toString());
			}
			case 2 -> {
				int total = names.stream().mapToInt(String::length).sum();
				System.out.println("Total No of characters in the List: " + total);
			}
			case 3 -> {
				System.out.println(names.stream().filter(Assigment013::startsWithA).toList());
			}
			case 4 -> {
				System.out.println(numbers.stream().filter(Assigment013::skipFirstTwo).toList());
			}
			case 5->{
				System.out.println(numbers.stream().filter(Assigment013::getFirstThree).mapToInt(num->num).sum());
			}
			case 6->{
				System.out.println(students.stream().map(Assigment013::getStudentName).toList());
			}
			case 7->{
				students.stream().forEach(Assigment013::countStudentInEachDep);
				System.out.println("CSE: "+cseStudents+"  MECH: "+mechStudents+"  IT: "+itStudents+" EEE: "+eeeStudents);
				cseStudents=0;
				mechStudents=0;
				itStudents=0;
				eeeStudents=0;
			}
			case 8->{
				System.out.println("Students By Departments: ");
				students.stream().sorted(Comparator.comparing(Student::getDepartment)).toList().forEach(student-> System.out.println(student.getName()+" | "+student.getDepartment()));
				System.out.println("\nStudents By marks: ");
				students.stream().sorted(Comparator.comparing(Student::getMarks)).toList().forEach(student-> System.out.println(student.getName()+" | "+student.getMarks()));
			}
			case 9->{
				Map<String, Optional<Student>> youngestStudent =  students.stream().collect(Collectors.groupingBy(Student::getDepartment, Collectors.minBy(Comparator.comparingInt(Student::getAge))));
				youngestStudent.forEach((department,studentOptional)->{
					studentOptional.ifPresent(student->
						System.out.println(department+":"+student.getName())
					);
				});
			}
			case 10->{
				System.out.println(students.stream().collect(Collectors.groupingBy(Student::getDepartment, Collectors.averagingInt(Student::getMarks))).entrySet().stream().max(Map.Entry.comparingByValue()));
			}
			default -> {
				System.out.println("Invalid input...");
			}
			}
		}
	}

	private static Collector toMap(Object object, Object object2) {
		// TODO Auto-generated method stub
		return null;
	}
}
