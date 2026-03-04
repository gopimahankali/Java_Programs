<<<<<<< HEAD
package Problems;

public class Capitals_Small_Special {

	public static void main(String[] args) {
	String str = "GOPIshankar@%&$£";
	String upper ="";
	String lower ="";
	String special ="";
	char[] chars = str.toCharArray();
	for(int i=0; i<chars.length; i++) {
		if(chars[i]>= 'A' && chars[i]<='Z') {
			upper +=chars[i];
			
		}else if(chars[i]>='a'&& chars[i]<='z') {
			lower +=chars[i];
			
		}else {
			special +=chars[i];
		}
	}
	System.out.println("Upper Case :"+upper);
	System.out.println("Lower Case :"+lower);
	System.out.println("Special Case :"+special);
	}
}
=======
package Problems;

public class Capitals_Small_Special {

	public static void main(String[] args) {
	String str = "GOPIshankar@%&$£";
	String upper ="";
	String lower ="";
	String special ="";
	char[] chars = str.toCharArray();
	for(int i=0; i<chars.length; i++) {
		if(chars[i]>= 'A' && chars[i]<='Z') {
			upper +=chars[i];
			
		}else if(chars[i]>='a'&& chars[i]<='z') {
			lower +=chars[i];
			
		}else {
			special +=chars[i];
		}
	}
	System.out.println("Upper Case :"+upper);
	System.out.println("Lower Case :"+lower);
	System.out.println("Special Case :"+special);
	}
}
>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
