package hello;
import java.util.Scanner;
public class hello {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the l");
		int l=sc.nextInt();
		System.out.println("Enter the b");
		int b=sc.nextInt();
		int perimeter=2*(l+b);
		int area=l*b;
		System.out.println(perimeter);
		System.out.println(area);
		sc.close();
	}	
}