import java.util.Scanner;
public class Q_16 {
	public static boolean isValidPassword(String pass) {
		int len = pass.length();
		if(len<8) {
			return false;
		}
		for(int i=0;i<pass.length();i++) {
			char c = pass.charAt(i);
			if(!Character.isLetterOrDigit(c)) {
				return false;
			}
		}
		int count = 0;
		for(int i=0;i<pass.length();i++) {
			char b = pass.charAt(i);
			if(Character.isDigit(b)) {
				count++;
			}
		}
		if(count< 2) {
			return false;
		}
		return true;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Input your password: ");
		String pass = sc.next();
		if(isValidPassword(pass)) {
			System.out.println("Valid Password");
		}else {
			System.out.println("Invalid Password");
		}
		sc.close();
	}

}
