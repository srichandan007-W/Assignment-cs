import java.util.Scanner;
public class Q_14 {
	public static String toTitleCase(String str) {
		String[] arr = str.trim().split("\\s+");
		for(int i =0;i<arr.length;i++) {
			arr[i] = Character.toUpperCase(arr[i].charAt(0))+arr[i].substring(1).toLowerCase();
		}
		String new_str = "";
		for(String x:arr) {
			new_str+=x+" ";
		}
		return new_str.trim();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the statement: ");
		String s = sc.nextLine();
		System.out.println("Converted String: "+toTitleCase(s));
		sc.close();
	}

}
