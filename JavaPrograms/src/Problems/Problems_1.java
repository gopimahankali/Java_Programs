<<<<<<< HEAD
package Problems;

public class Problems_1 {
	public static String reverse(String str) {
		if(str==null||str.length()<=1) {
			return str;
		}else {
			return reverse(str.substring(1))+str.charAt(0);
		}
		
	}
	public static void main(String[] args) {
//String str = "gopi";
//String rev = new StringBuilder(str).reverse().toString();
//System.out.println(rev);
System.out.println(reverse("gopi"));
String word = "gopi";
String rev = "";
char[] chars = word.toCharArray();
for(int i=chars.length-1; i>=0; i--) {
	rev+= chars[i];
}

System.out.println(rev);
	}
}
=======
package Problems;

public class Problems_1 {
	public static String reverse(String str) {
		if(str==null||str.length()<=1) {
			return str;
		}else {
			return reverse(str.substring(1))+str.charAt(0);
		}
		
	}
	public static void main(String[] args) {
//String str = "gopi";
//String rev = new StringBuilder(str).reverse().toString();
//System.out.println(rev);
System.out.println(reverse("gopi"));
String word = "gopi";
String rev = "";
char[] chars = word.toCharArray();
for(int i=chars.length-1; i>=0; i--) {
	rev+= chars[i];
}

System.out.println(rev);
	}
}
>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
