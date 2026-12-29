import java.util.Scanner;
public class Q_08D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number you want: ");
		int n = sc.nextInt();
		int A = 64;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print((char)(j+A)+" ");
			}
			System.out.println();
		}
	}

}
