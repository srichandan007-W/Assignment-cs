import java.util.Scanner;
public class Q_10 {
	public static double areaSquare(int s) {
		return s*s;
	}
	public static double areaRectangle(int l,int b) {
		return l*b;
	}
	public static double areaCircle(int r) {
		return Math.PI*Math.pow(r, 2);
	}
	public static double areaTriangle(int b,int h) {
		return 0.5*b*h;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("== AREA CALCULATOR (Method Overloading) === ");
		System.out.println("1. Area of Square ");
		System.out.println("2. Area of Rectangle ");
		System.out.println("3. Area of Circle "); 
		System.out.println("4. Area of Triangle ");
		System.out.println("5. Exit ");
		System.out.println("Enter your choice: ");
		int n = sc.nextInt();
		switch (n) {
		case 1:
			System.out.println("Enter the length of the sqaure: ");
			int s = sc.nextInt();
			System.out.println("Area of the square is: "+areaSquare(s));
			break;
		case 2:
			System.out.println("Enter the length of the reactangle: ");
			System.out.println("Enter the width of the rectangle:" );
			int l = sc.nextInt();
			int b = sc.nextInt();
			System.out.println("Area of the square is: "+areaRectangle(l,b));
			break;
		case 3:
			System.out.println("Enter the radius of the circle: ");
			int r = sc.nextInt();
			System.out.println("Area of the square is: "+areaCircle(r));
			break;
		case 4:
			System.out.println("Enter the base of the Triangle: ");
			System.out.println("Enter the height of the Triangle: ");
			int b_ = sc.nextInt();
			int h_ = sc.nextInt();
			System.out.println("Area of the square is: "+areaTriangle(b_,h_));
			break;
		case 5:
			break;
		default:
			System.out.println("Please enter a valid number");
		}
		sc.close();
	}

}
