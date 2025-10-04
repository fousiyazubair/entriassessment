package javaprogrammereverse;

public class ReverseOfAString {

	public static void main(String[] args) {
        String original="Automation";
        String reverse="";
        char ch;
        for(int i=0;i<original.length();i++)
        {
        	ch=original.charAt(i);
        	reverse=ch+reverse;
        }
	System.out.println(reverse);
	}
	

}
