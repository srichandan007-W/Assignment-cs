import java.util.Scanner;
public class Q_14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the degree: ");
		double cos = 1.0;
		double degree = sc.nextInt();
		double radians = Math.toRadians(degree);
		System.out.println("Enter the limit: ");
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			int power = 2*i;
			double fact=1.0;
			for(int j=1;j<=power;j++) {
				fact*=j;
			}
			double term = Math.pow(radians,power)/fact;
			if(Math.abs(term) < 1e-6) {
				break;
			}
			if(i%2 == 0) {
				cos += term;
			}else {
				cos-=term;
			}
		}
		int trunder = (int)(cos*10000)/10000;
		System.out.println("Cos(x): "+cos);
	}

}
