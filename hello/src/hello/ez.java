package hello;

import java.util.Scanner;

public class ez {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the p");
		double p=sc.nextDouble();
		System.out.println("Enter the r");
		double r=sc.nextDouble();
		System.out.println("Enter the t");
		double t=sc.nextDouble();
		double si=(p*r*t)/100;
		double total=p+si;
		double dis=si*0.02;
		double fin=total-dis;
		System.out.println(si);
		System.out.println(total);
		System.out.println(dis);
		System.out.println(fin);
		sc.close();
	}

}
