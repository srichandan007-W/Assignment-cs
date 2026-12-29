import java.util.Scanner;
public class Q_1 {
	public static boolean twistedprime(int n) {
		int sum = 0;
		int sum_ = 0;
		for(int i=1;i<n;i++) {
			if(n%i == 0) {
				sum++;
			}
		}
		int rev =0;
		while(n>0) {
			rev = rev*10 + n%10;
			n/=10;
		}
		for(int i=1;i<rev;i++) {
			if(rev%i == 0) {
				sum_++;
			}
		}
		if(sum == 1 && sum_ == 1) {
			return true;
		}else {
			return false;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number: ");
		int n = sc.nextInt();
		if(twistedprime(n)) {
			System.out.println(n+" is twisted prime");
		}else {
			System.out.println(n+" is not twisted prime");
		}
	}

}
