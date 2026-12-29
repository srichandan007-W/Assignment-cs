import java.util.Scanner;
public class Z_HA1 {
	public static double volume(int side) {
		return side*side*side;
	}
	public static double volume(double length,double width,double height) {
		return length*width*height;
	}
	public static double volume(double radius) {
		return (4/3)*Math.PI*Math.pow(radius, 3);
	}
	public static double volume(double radius,double height) {
		return Math.PI*Math.pow(radius, 2)*height;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("=====Volume calculator by overloading");
		System.out.println("1. Volume of Cube ");
		System.out.println("2. Volume of cuboid ");
		System.out.println("3. Volume of the sphere ");
		System.out.println("4. Volume of the Cylinder ");
		System.out.println("5. Exit ");
		System.out.println("Enter your choice: ");
		int choice = sc.nextInt();
		switch (choice) {
		case 1:
			System.out.println("Enter the side: ");
			int side = sc.nextInt();
			System.out.println("Voulume of the cube is "+volume(side));
			break;
		case 2:
			System.out.println("Enter the length: ");
			double length = sc.nextDouble();
			System.out.println("Enter the width: ");
			double width = sc.nextDouble();
			System.out.println("Enter the height: ");
			double height = sc.nextDouble(); 
			System.out.println("Voulume of the cuboid is "+volume(length,width,height));
			break;
		case 3:
			System.out.println("Enter the radius: ");
			double radius = sc.nextInt();
			System.out.println("Voulume of the sphere is "+volume(radius));
			break;
		case 4:
			System.out.println("Enter the radius: ");
			double radius_ = sc.nextInt();
			System.out.println("Enter the height: ");
			double height_ = sc.nextInt();
			System.out.println("Voulume of the cube is "+volume(radius_,height_));
			break;
		case 5:
			System.out.println("You are leaving the volume calculator");
			break;
		default:
			System.out.println("Enter a valid input");
			break;
		}
		sc.close();
	}

}
