import java.util.Scanner;
public class Q_04 {
	public static double area(int n,int l) {
		double area = (n*Math.pow(l, 2))/(4*Math.tan(Math.PI/n));
		return area;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of side of the polygon: ");
		int n = sc.nextInt();
		System.out.println("Enter the length fo each side of the polygon: ");
		int l = sc.nextInt();
		System.out.println("Area of the regular polygon: "+area(n,l));
	sc.close();
	}
}
