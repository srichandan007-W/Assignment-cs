import java.util.Scanner;
public class Q_13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n: ");
		int n = sc.nextInt();
		double sum = 0;
		for(int i=1;i<=n;i++) {
			double x = Math.powExact(i, 2);
			sum+=1/x;
		}
		System.out.println("sum: "+sum);
	}

}
