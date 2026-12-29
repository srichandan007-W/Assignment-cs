import java.util.Scanner;
public class Q_07 {
	public static int numberOfDaysInaYear(int year) {
		boolean result = (year%4 == 0)?(year%100 == 0)?false:true:year%400 == 0?true:false;
		if(result) {
			return 366;
		}else {
			return 365;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the beingning of the years: ");
		int a = sc.nextInt();
		System.out.println("Enter the end of the years: ");
		int b = sc.nextInt();
		System.out.println("Year        Days");
		for(int i=a;i<=b;i++) {
			System.out.println(i+"        "+numberOfDaysInaYear(i));
		}
		sc.close();
	}

}
