
public class Q_02 {
	public static int countDigits(int n) {
		if(n == 0) {
			return 1;
		}
		int j = 0;
		while(n>0) {
			j++;
			n/=10;
		}
		return j;
	}
	public static int power(int a,int b) {
		int result = 1;
		for(int i=0;i<b;i++) {
			result*=a;
		}
		return result;
	}
	public static boolean isArmstrong(int n) {
		int digitcount = countDigits(n);
		int orig = n;
		int sum = 0;
		while(n !=0) {
			int k = n%10;
			sum+=power(k,digitcount);
			n/=10;
		}
		return orig == sum;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int v = 0;
		System.out.println("Armstrong Numbers from 100 to 10000: ");
		for(int i = 100;i<=10000;i++) {
			if(isArmstrong(i)) {
				v++;
				System.out.println(i);
			}
		}
		System.out.println("Total no of the armstrong number is: "+v);
	}
}
