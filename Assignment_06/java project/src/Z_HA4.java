import java.util.Scanner;
public class Z_HA4 {
	public static void countCharacter(String str) {
		int count_number = 0;
		int count_upper = 0;
		int count_lower = 0;
		int count_special_character = 0;
		for(int i=0;i<str.length();i++) {
			char c = str.charAt(i);
			if(Character.isDigit(c)) {
				count_number++;
			}else if(Character.isUpperCase(c)) {
				count_upper++;
			}else if(Character.isLowerCase(c)) {
				count_lower++;
			}else {
				count_special_character++;
			}
		}
		System.out.println("Uppercase Letter: "+count_upper);
		System.out.println("Lowercase Letter: "+count_lower);
		System.out.println("Digits: "+count_number);
		System.out.println("Special Character: "+count_special_character);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the input here: ");
		String s = sc.nextLine();
		countCharacter(s);
		sc.close();
	}

}
