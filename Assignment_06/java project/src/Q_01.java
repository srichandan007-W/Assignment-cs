import java.util.Scanner;
public class Q_01 {
	public static int additionsimple(int x,int y) {
		return x+y;
	}
	public static int subtractionsimple(int x,int y) {
		return x-y;
	}
	public static int multipliactionsimple(int x,int y) {
		return x*y;
	}
	public static int divisionsimple(int x,int y) {
		return x/y;
	}
	public static int remaindersimple(int x,int y) {
		return x%y;
	}
	public static double squarerootsimple(int x) {
		return Math.pow(x,0.5);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("----- SIMPLE CALCULATOR -----"); 
		System.out.println("1. Addition ");
		System.out.println("2. Subtraction ");
		System.out.println("3. Multiplication ");
		System.out.println("4. Division ");
		System.out.println("5. Remainder ");
		System.out.println("6. Square Root ");
		System.out.println("7. Exit ");
		System.out.println("Choose an number: ");
		int choose = sc.nextInt();
		switch (choose) {
		case 1: 
			System.out.println("Enter the 1st number: ");
			int x = sc.nextInt();
			System.out.println("Enter the 2nd number: ");
			int y = sc.nextInt();
			System.out.println("sum of number: "+additionsimple(x,y));
			break;
		case 2: 
			System.out.println("Enter the 1st number: ");
			int a = sc.nextInt();
			System.out.println("Enter the 2nd number: ");
			int b = sc.nextInt();
			System.out.println("Differnce of number: "+subtractionsimple(a,b));
			break;
		case 3: 
			System.out.println("Enter the 1st number: ");
			int c = sc.nextInt();
			System.out.println("Enter the 2nd number: ");
			int d = sc.nextInt();
			System.out.println("Product of number: "+multipliactionsimple(c,d));
			break;
		case 4: 
			System.out.println("Enter the 1st number: ");
			int e = sc.nextInt();
			System.out.println("Enter the 2nd number: ");
			int f = sc.nextInt();
			if(f == 0) {
				System.out.println("Division by 0 error");
			}else {
				System.out.println("Division of the number: "+divisionsimple(e,f));
			}
			break;
		case 5: 
			System.out.println("Enter the 1st number: ");
			int g = sc.nextInt();
			System.out.println("Enter the 2nd number: ");
			int h = sc.nextInt();
			System.out.println("Remainder of the number: "+remaindersimple(g,h));
			break;
		case 6: 
			System.out.println("Enter the number: ");
			int i = sc.nextInt();
			
			System.out.println("Product of number: "+squarerootsimple(i));
			break;
		case 7: 
			System.out.println("Turning off the calculator");
			break;
		default:
			System.out.println("Wrong inputput please choose between 1-7: ");
		}
	sc.close();
	}

}
