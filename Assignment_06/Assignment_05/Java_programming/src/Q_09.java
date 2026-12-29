import java.util.Scanner;
public class Q_09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double sin = 0.0;
		System.out.println("Enter the x: ");
		double degree = sc.nextDouble();
		double x = Math.toRadians(degree);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			int power = 2*i-1;
			double fact = 1.0;
			for(int j=1;j<=power;j++) {
				fact*=j;
			}
			double term = Math.pow(x,power)/fact;
			if (Math.abs(term) < 1e-6) {
                break;
            }
			if(i%2 != 0) {
				sin += term;
			}else {
				sin-= term;
			}
		}
	double truncated = (int)(sin * 10000) / 10000.0;
	System.out.println("sin(x) = " + truncated);
	}

}
