import java.util.Scanner;
public class Q_03 {
	public static int getPentagonalsnumber(int n) {
		int y = n*(3*n-1)/2;
		return y;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = 1;
		while(n<=100) {
			if(n%10 != 0) {
				int x = n*(3*n-1)/2;
				System.out.printf("%-6d",x);
				n++;
			}else {
				int x = n*(3*n-1)/2;
				System.out.printf("%-6d",x);
				n++;
				System.out.println();
			}
		}
		System.out.println("Enter the position for pentagonal number: ");
		int k = sc.nextInt();
		System.out.println(getPentagonalsnumber(k));
	sc.close();
	}
}
