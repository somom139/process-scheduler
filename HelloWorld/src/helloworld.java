import java.util.Scanner;
public class helloworld {
	public static void main(String[] args) {
		int a,b;
		Scanner s=new Scanner(System.in);
		System.out.println("enter the range");
		System.out.println("Start number:");
		a=s.nextInt();
		System.out.println("End number");
		b=s.nextInt();
		System.out.println("The range is between"+a+"and"+b);
		s.close();
	}
}
