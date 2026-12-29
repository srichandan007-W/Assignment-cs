import java.util.Scanner;
public class Q_6 {
	public static double resiprocalseries(int n) {
		double sum = 0;
		for(int i=1;i<=n;i++) {
			if(i%2 != 0) {
				sum += 1.0/i;  
			}else {
				sum-= 1.0/i;
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		System.out.println("sum = "+resiprocalseries(n));
	}

}
