import java.util.Scanner;
public class Q_08 {
	public static int largestNumber(int n) {
		int max = 0;
		while(n>0) {
			int i = n%10;
			max = Math.max(max, i);
			n/=10;
		}
		return max;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		System.out.println("Largest digit: "+largestNumber(n));
		sc.close();
	}
}
