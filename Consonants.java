package abhi1;

public class Consonants{
public static void main(String []args) {
	System.out.println(countConsonants("abhijit"));
}
public static int countConsonants(String s) {
	int count=0;
	for(int i=0;i<s.length();i++) {
//		char c=s.charAt(i);
		if(s.charAt(i)!='a'&&s.charAt(i)!='e'&&s.charAt(i)!='i'&&s.charAt(i)!='o'&&s.charAt(i)!='u') {
			count++;
		}
	}
	return count;
}
}
