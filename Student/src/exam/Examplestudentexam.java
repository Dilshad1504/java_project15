package exam;
import student.*; // * means importing all classes
public class Examplestudentexam extends Student{
	public void displayInfo() {
		System.out.println("The departmennt of the student is " + Department);
	}
	public static void main(String args[]) {
//		Student s1 = new Student(1, "Dilshad", "AIML", 'C');
		Examplestudentexam obj = new Examplestudentexam();
		obj.Department = "AIML";
		obj.displayInfo();
	}
}
