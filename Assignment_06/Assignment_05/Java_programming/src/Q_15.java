import java.util.Scanner;
public class Q_15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: (n>3)");
		int n = sc.nextInt();
		if(n < 3) {
			System.out.println("Enter a no greater the 3");
		}else {
			int a = 0;
			int b = 1;
			int c = 1;
			System.out.print(a+" "+b+" "+c+" ");
			for(int i=4;i<=n;i++) {
				int next = a+b+c;
				System.out.print(next+" ");
				a = b;
				b = c;
				c = next;
			}
		}
		
		
	}

}
