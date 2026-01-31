package abhi1;

public class DigitCount {

	public static void main(String[] args) {
		countdigit("abhijit12456");
		
	}
	public static void countdigit(String s){
		int count=0;
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(c>='0'&&c<='9') {
				count++;
			}
		}
		
		System.out.println("No Of digits: "+count);
	}

}
