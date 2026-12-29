import java.util.Scanner;
public class Q_12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the intiation point: ");
		int a = sc.nextInt();
		System.out.println("Enter the end Point: ");
		int b = sc.nextInt();
		for(int i=a;i<=b;i++) {
			int fact = 1;
			for(int j=1;j<=i;j++) {
				fact*=j;
			}
			System.out.println("Factorial of "+i+" is: "+fact);
		}
	}

}
