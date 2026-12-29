import java.util.Scanner;
public class Q_15 {
	public static boolean isPalindrome(String str) {
		String hop = "";
		for(int i=str.length()-1;i>=0;i--) {
			hop+=str.charAt(i);
		}
		return hop.equalsIgnoreCase(str);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the word: ");
		String s = sc.next();
		if(isPalindrome(s)) {
			System.out.println(s+" is palindrome");
		}else {
			System.out.println(s+" is not a palindrome");
		}
		sc.close();
	}

}
