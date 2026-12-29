import java.util.Scanner;
public class Z_HA5 {
	public static void stringOperation(String s) {
		int len = s.length()-1;
		char f = s.charAt(0);
		char l = s.charAt(len);
		String new_ = "";
		for(int i=0;i<s.length();i++) {
			new_+=Character.toUpperCase(s.charAt(i));
		}
		String new__ = "";
		for(int i=0;i<s.length();i++) {
			new__+=Character.toLowerCase(s.charAt(i));
		}
		boolean uff = s.contains("java");
		boolean oho = s.startsWith("hello");
		boolean dod = s.endsWith("world");
		String sr = s.trim();
		String new___ = s.replace("a", "@");
		String h_ = s.substring(2,7);
		System.out.println("Lenght of the String: "+len);
		System.out.println("First character: "+f);
		System.out.println("Last character: "+l);
		System.out.println("String in uppercase: "+new_);
		System.out.println("String in lowercase: "+new__);
		System.out.println("Does the string contain java: "+uff);
		System.out.println("Does the string starts with Hello: "+oho);
		System.out.println("Does the string Ends with World: "+dod);
		System.out.println("Trimmed string: "+sr);
		System.out.println("String after replacing a with @: "+new___);
		System.out.println("Substring from index 2 to 7: "+h_);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string: ");
		String s = sc.nextLine();
		stringOperation(s);
		sc.close();
	}

}
