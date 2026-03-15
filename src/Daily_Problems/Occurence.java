package Daily_Problems;

import java.util.Scanner;

public class Occurence {
	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter String Value : ");
       String name = sc.next();
       char[] ch = name.toCharArray();
       for(int i = 0; i<ch.length; i++ ) {
    	   int count = 0;
    	   for(int j = 0; j<ch.length; j++) {
    		   if(ch[i]==ch[j] && j<i) {
    			   break;
    		   }
    		   if(ch[i]==ch[j])
    			   count++;
    	   }
    	   if(count>0)
    		   System.out.println("Occurence of "+ch[i]+" : "+count);
       }
       
    }

}
