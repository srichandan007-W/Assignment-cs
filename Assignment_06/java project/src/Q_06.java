import java.util.Scanner;
public class Q_06 {
	public static int sumofDivisor(int n) {
		int sum = 0;
		for(int i=1;i<n;i++) {
			if(n%i == 0) {
				sum+=i;
			}
		}
		return sum;
	}
	public static boolean isFriendlypair(int a,int b) {
		double x = (double)sumofDivisor(a)/a;
		double y = (double)sumofDivisor(b)/b;
		return x == y;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number: ");
		int a = sc.nextInt();
		System.out.println("Enter the second number: ");
		int b = sc.nextInt();
		System.out.println("Sum of the divisor of "+a+" : "+sumofDivisor(a));
		System.out.println("Sum of the divisor of "+b+" : "+sumofDivisor(b));
		System.out.println();
		if(isFriendlypair(a,b)) {
			System.out.println(a+" and "+b+" are friendly pair.");
		}else {
			System.out.println(a+" and "+b+" are not a friendly pair.");
		}
		sc.close();
	}

}
