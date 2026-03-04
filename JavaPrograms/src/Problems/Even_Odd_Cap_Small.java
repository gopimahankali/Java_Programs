<<<<<<< HEAD
package Problems;

public class Even_Odd_Cap_Small {
public static void main(String[] args) {
	String str = "Automation";
	String upper = "";
	String lower = "";
	char[] chars = str.toCharArray();
	for(int i=0; i<chars.length; i++) {
		if(i%2!=0) {
			upper += Character.toUpperCase(chars[i]);
		}else if(i%2==0) {
			lower += Character.toLowerCase(chars[i]);
		}
	}
		
	System.out.println(upper);
	System.out.println(lower);
}
}
=======
package Problems;

public class Even_Odd_Cap_Small {
public static void main(String[] args) {
	String str = "Automation";
	String upper = "";
	String lower = "";
	char[] chars = str.toCharArray();
	for(int i=0; i<chars.length; i++) {
		if(i%2!=0) {
			upper += Character.toUpperCase(chars[i]);
		}else if(i%2==0) {
			lower += Character.toLowerCase(chars[i]);
		}
	}
		
	System.out.println(upper);
	System.out.println(lower);
}
}
>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
