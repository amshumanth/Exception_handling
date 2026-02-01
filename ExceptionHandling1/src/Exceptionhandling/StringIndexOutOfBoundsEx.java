package Exceptionhandling;

public class StringIndexOutOfBoundsEx {

	public static void main(String[] args) {
		String name = "Amshu";
		System.out.println(name.charAt(0));
		System.out.println(name.charAt(4));
		try {
		System.out.println(name.charAt(7));
		}
		catch(Exception ae) {
			System.out.println(ae);
		}

	}

}
