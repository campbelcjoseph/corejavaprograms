package decisionpack;

import java.util.Scanner;

public class SwitchVowel {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		char vowel;
		
		
		System.out.println("Enter Character:");
		vowel=sc.next().charAt(0);
		vowel=Character.toLowerCase(vowel);
		
		switch(vowel) {
		case 'a':													
			System.out.println("vowel");
			break;													//case 'a','b':
		case 'e':														//System.out.println("vowel");
			System.out.println("vowel");                                //break;
			break;
		case 'i':
			System.out.println("vowel");
			break;
		case 'o':
			System.out.println("vowel");
			break;
		case 'u':
			System.out.println("vowel");
			break;
		default:
			System.out.println("invalid");
			
		}
		
		sc.close();
		

	}

}
