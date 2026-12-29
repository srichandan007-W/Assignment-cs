import java.util.Scanner;
public class Z_HA3 {
	public static int countSpaces(String str) {
		int count = 0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i) == ' ') {
				count++;
			}
		}
		return count;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner((System.in));
		System.out.println("Enter the string: ");
		String s = sc.nextLine();
		System.out.println("Number of spaces in the string: "+countSpaces(s));
		sc.close();
	}

}
