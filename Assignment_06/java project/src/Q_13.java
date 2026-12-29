import java.util.Scanner;
public class Q_13 {
	public static int countWords(String s) {
		int wordCount = s.trim().split("\\s+").length;
		return wordCount;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the sentence: ");
		String s= sc.nextLine();
		System.out.println("The number of word in the sentence is : "+countWords(s));
		sc.close();
	}

}
