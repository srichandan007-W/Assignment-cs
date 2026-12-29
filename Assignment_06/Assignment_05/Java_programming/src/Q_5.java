import java.util.Scanner;
public class Q_5 {
	public static int sumseries(int n) {
		int sum = 0;
		for(int i=1;i<= n;i++) {
			for(int j=1;j<=i;j++) {
				sum+=j;
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		System.out.println("The sum of the series: "+sumseries(n));
	}

}
