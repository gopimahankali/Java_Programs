<<<<<<< HEAD
package Problems;

public class Integer_Reverse {

	public static void main(String[] args) {
		int a = 1234;
//		String str = String.valueOf(a);
//		String rev = "";
//		char[] chars = str.toCharArray();
//		for(int i = chars.length-1; i>=0; i--) {
//			rev+=chars[i];
//		}
//		int b = Integer.parseInt(rev);
//		System.out.println(b);
		
		int rev =0;
		while(a!=0) {
			int remainder = a%10;
			rev = rev*10+remainder;
			a/=10;
			
		}
		System.out.println(rev);
		

	}

}
=======
package Problems;

public class Integer_Reverse {

	public static void main(String[] args) {
		int a = 1234;
//		String str = String.valueOf(a);
//		String rev = "";
//		char[] chars = str.toCharArray();
//		for(int i = chars.length-1; i>=0; i--) {
//			rev+=chars[i];
//		}
//		int b = Integer.parseInt(rev);
//		System.out.println(b);
		
		int rev =0;
		while(a!=0) {
			int remainder = a%10;
			rev = rev*10+remainder;
			a/=10;
			
		}
		System.out.println(rev);
		

	}

}
>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
