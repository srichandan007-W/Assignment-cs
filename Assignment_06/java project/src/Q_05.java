import java.util.Scanner;
public class Q_05 {
	public static int collatzLength(int n) {
		if(n<0) {
			return 0;
		}
		int c = 0;
		while(n != 1) {
			if(n%2 == 0) {
				n = n/2;
			}else {
				n = 3*n+1;
			}
			c++;
		}
		return c;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the statrt value: ");
		int n = sc.nextInt();
		System.out.println("collatz length: "+collatzLength(n));
		sc.close();
	}

}
