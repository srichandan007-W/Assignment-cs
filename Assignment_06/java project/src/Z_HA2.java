import java.util.Scanner;
public class Z_HA2 {
	public static boolean consecutive(int a,int b,int c) {
		if(b == a+1 && c == b+1) {
			return true;
		}else {
			return false;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number: ");
		int a = sc.nextInt();
		System.out.println("Enter the second number: ");
		int b = sc.nextInt();
		System.out.println("Enter the third number: ");
		int c = sc.nextInt();
		System.out.println("Check whether the three said numbers are consecutive or not => "+consecutive(a,b,c));
		sc.close();
	}

}
