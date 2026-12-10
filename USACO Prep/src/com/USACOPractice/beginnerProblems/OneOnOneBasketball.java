/**
 * 
 */
package com.USACOPractice.beginnerProblems;

import java.util.Scanner;

/**
 * 
 */
public class OneOnOneBasketball {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input1 = "A2B1A2B2A1A2A2A2";
		String input2 = "A2B2A1B2A2B1A2B2A1B2A1A1B1A1A2";
		int AlicePoints = 0, BarbaraPoints = 0;
		for (int i = 0; i < input2.length(); i+=2) {
			if (input2.substring(i, i + 1).equals("A")) 
				AlicePoints += Integer.parseInt(input2.substring(i + 1, i + 2));
			
			else
				BarbaraPoints += Integer.parseInt(input2.substring(i + 1, i + 2));
		}
		System.out.println((AlicePoints > BarbaraPoints) ? "A":"B"); //Obviously, there's a logical error if they're equal.
	}

}

class correctSolutionOneOnOneBasketball {
	public static void main (String[] args) {
		String in = new Scanner(System.in).next(); //.next() reads up to whitespace delimiter, .nextLine() reads up to \n
		System.out.println(in.charAt(in.length() - 2));
	}
}
