import java.util.Scanner;
public class Q_11 {
	public static int count(String str,char a) {
		int sum = 0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i) == a) {
				sum++;
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string: ");
		String s = sc.next();
		System.out.println("Enter the character: ");
		char t = sc.next().charAt(0);
		System.out.println("the number of occurance of "+t+" in "+s+" is "+count(s,t));
		sc.close();
	}
}
