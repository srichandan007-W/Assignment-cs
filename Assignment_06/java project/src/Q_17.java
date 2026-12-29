import java.util.Scanner;
public class Q_17 {
	public static char middleChar(String s) {
		int len = s.length()-1;
		if(len%2 == 0) {
			char mid_odd = s.charAt((int)(len+1)/2);
			return mid_odd;
		}else {
			char mid_even = s.charAt((len/2)+1);
			return mid_even;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your word here: ");
		String s = sc.next();
		System.out.println("The middle character of the string is "+middleChar(s));
		sc.close();
	}

}
