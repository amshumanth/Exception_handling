package Exceptionhandling;

public class ClassNotFoundEx {

	public static void main(String[] args) {
		try {
		Class.forName("ABC");
		}catch(Exception a) {
			System.out.println(a);
		}
	}

}
