package AccentureProblems;

import javax.xml.transform.Templates;

public class OctalToDecimal {
	public static int decimal(int n) {
		int decimal =0;
		int octal = 1;
		int rem =0;
		while(n!=0) {
			rem = n % 10;
			decimal += octal*rem;
			octal *=8;
			n/=10;
		}
		return decimal;
	}
	public static void main(String[] args) {
		int octal = 157;
		System.out.println("Octal : "+octal+"to Decimal : "+decimal(octal));
	}
}
