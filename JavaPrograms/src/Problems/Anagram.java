<<<<<<< HEAD
package Problems;

public class Anagram {
	public static void main(String[] args) {
		String str1 = "eat";
		String str2 = "set";
		char[] char1 = str1.toCharArray();
		char[] char2 = str2.toCharArray();
		int count =0;
		for(int i=0; i<char1.length; i++) {
			for(int j=0; j<char2.length; j++) {
				if(char1[i]==char2[j]) {
					count++;	
				}
			}
		}
		if(count==char1.length) {
			System.out.println("anagram");
		}else {
			System.out.println("not anagram");
		}
		
		
	}

}
=======
package Problems;

public class Anagram {
	public static void main(String[] args) {
		String str1 = "eat";
		String str2 = "set";
		char[] char1 = str1.toCharArray();
		char[] char2 = str2.toCharArray();
		int count =0;
		for(int i=0; i<char1.length; i++) {
			for(int j=0; j<char2.length; j++) {
				if(char1[i]==char2[j]) {
					count++;	
				}
			}
		}
		if(count==char1.length) {
			System.out.println("anagram");
		}else {
			System.out.println("not anagram");
		}
		
		
	}

}
>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
