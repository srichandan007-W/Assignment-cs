import java.util.Scanner;
public class Q_12 {
	public static int countVowel(String s) {
		int count = 0;
		for(int i=0;i<s.length();i++) {
			char c = s.charAt(i);
			if(c == 'a' ||c == 'e' || c == 'i'||c=='o'||c == 'u'||c == 'A' ||c == 'E' || c == 'I'||c=='O'||c=='U' ) {
				count++;
			}
		}
		return count;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string : ");
		String s = sc.next();
		System.out.println("Number of the vowel in the string is "+countVowel(s));
		sc.close();
	}

}
