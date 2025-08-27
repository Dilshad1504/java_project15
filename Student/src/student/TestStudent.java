package student;

public class TestStudent {
	public static void main(String[] arg) {
//		Student student1 = new Student(153,"Mohammad Dilshad", "AI", 'C'); // parameterize contructor
//		Student student2 = new Student(); // default constructor
//		Student student3 = new Student(student1); //copy constructor
		
		RegularStudent rs = new RegularStudent(153, "Dilshad", "AI", 'C', 80, "H506");
		rs.displayInfo();
		rs.payFee();
		
//		public void super.displayInfo();
		
		
		
		
		
//		student1.Department="AI";
//		student1.Name="Mohammad Dilshad";
//		student1.Roll_Number=153;
//		student1.section='C';
//		student1.No_of_hours=8;
//		student1.displayInfo();
//		student1.studying(5);
//		student1.playing();
//		student2.displayInfo();
//		Student.College_Name="IIT";
//		student1.College_Name="NIT";
//		student1.displayInfo();
		
	}
}
