import java.util.Scanner;
public class Q_11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number: ");
		int a = sc.nextInt();
		System.out.println("Enter the second number: ");
		int b = sc.nextInt();
		int prime_count = 0;
		int sum_ = 0;
		for(int i=a;i<=b;i++) {
			int count =0;
			for(int j=2;j<=i;j++) {
				if(i%j == 0) {
					count++;
				}
			}
			if(count ==1) {
				prime_count++;
				sum_+=i;
			}
			
		}
		System.out.println("Total no of prime no. between: "+prime_count);
		System.out.println("sum of all prime no. between: "+sum_);
	}

}
