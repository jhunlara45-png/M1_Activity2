import java.util.Scanner;
public class Activity2 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter your age: ");
		String age = scan.next();
		int x = Integer.parseInt(age);
		double y = x;
		System.out.println("Your age in int: " + x);
		System.out.println("Your age in double: " + y);

	}

}
