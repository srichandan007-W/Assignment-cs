import java.util.Scanner;
public class Q_09 {
	public static boolean isPalindrome(int n) {
		int rev = 0;
		int original = n;
		while(n>0) {
			rev = rev*10 + n%10;
			n/=10;
		}
		return original == rev;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number: ");
		int n = sc.nextInt();
		if(isPalindrome(n)) {
			System.out.println(n+" is a palindrome");
		}else {
			System.out.println(n+" is not a palindrome");
		}
		sc.close();
	}

}
