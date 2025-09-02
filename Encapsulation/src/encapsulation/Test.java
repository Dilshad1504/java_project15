package encapsulation;

public class Test {

	public static void main(String args[]) {
		Library l1 = new Library();
//		l1.borrowed_books=3; // we cannot change value because of encapsulation
		l1.borrowBook(); // we can change only using method which defined with in class of Library
		
	}
}