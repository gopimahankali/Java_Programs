<<<<<<< HEAD
package Problems;

public class SameString_1standLast_Reverse {
	public static void main(String[] args) {
		String str = "My name is Gopi";
		String[] words = str.split(" ");
		for(int i=0; i<words.length; i++) {
			if(i==0||i==words.length-1) {
				char[] chars = words[i].toCharArray();
				for(int j=chars.length-1; j>=0; j--) {
					System.out.print(chars[j]);
				}
				
			}else {
				System.out.print(" "+words[i]+" ");
				
			}
			
		}
		
	}
}

=======
package Problems;

public class SameString_1standLast_Reverse {
	public static void main(String[] args) {
		String str = "My name is Gopi";
		String[] words = str.split(" ");
		for(int i=0; i<words.length; i++) {
			if(i==0||i==words.length-1) {
				char[] chars = words[i].toCharArray();
				for(int j=chars.length-1; j>=0; j--) {
					System.out.print(chars[j]);
				}
				
			}else {
				System.out.print(" "+words[i]+" ");
				
			}
			
		}
		
	}
}

>>>>>>> branch 'master' of https://github.com/gopimahankali/Java_Programs.git
