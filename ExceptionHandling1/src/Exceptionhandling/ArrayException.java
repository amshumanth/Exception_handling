package Exceptionhandling;

public class ArrayException {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5};
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]);
		try {
		System.out.println(arr[5]);
		}
		catch(ArrayIndexOutOfBoundsException ae){
			System.out.println(ae);
		}
		System.out.println("After Exception");
	}
}
