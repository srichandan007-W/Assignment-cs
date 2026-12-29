import java.util.Scanner;
public class Q_2 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number: ");
		int a = sc.nextInt();
		System.out.println("Enter the second number: ");
		int b = sc.nextInt();
		double sum = 0;
		double sum_ = 0;
		for(int i=1;i<a;i++) {
			if(a%i == 0) {
				sum+=i;
			}
		}
		for(int j=1;j<b;j++) {
			if(b%j == 0) {
				sum_+=j;
			}
		}
		double num1 = a/sum;
		double num2 = b/sum_;
		if(num1 == num2) {
			System.out.println("Friendly pair");
		}else {
			System.out.println("Not a friendly pair");
		}
	}
}
