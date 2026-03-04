<<<<<<< HEAD
package Problems;

public class Palindrome {

	public static void main(String[] args) {
		String str = "madam";
		String rev ="";
		char[] chars = str.toCharArray();
		for(int i=chars.length-1; i>=0; i--) {
			rev+= chars[i];
		}
		if(rev.equals(str)) {
			System.out.println("is palindrome");
		}else {
			System.out.println("is not palindrome");
		}
	}

}
=======
package Problems;

public class Palindrome {

	public static void main(String[] args) {
		String str = "madam";
		String rev ="";
		char[] chars = str.toCharArray();
		for(int i=chars.length-1; i>=0; i--) {
			rev+= chars[i];
		}
		if(rev.equals(str)) {
			System.out.println("is palindrome");
		}else {
			System.out.println("is not palindrome");
		}
	}

}
>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
