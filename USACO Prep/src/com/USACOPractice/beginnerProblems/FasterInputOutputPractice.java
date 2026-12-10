/**
 * 
 */
package com.USACOPractice.beginnerProblems;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.InputStreamReader;

import java.util.StringTokenizer;

/**
 * 
 */
public class FasterInputOutputPractice {

	/**
	 * @param args
	 */
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		//Test case:
		//1 2 3
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); //Wrapping InputStreamReader (the raw bytes) in a BufferedReader (which buffers the input stream) enhances efficiency.
		PrintWriter pw = new PrintWriter(System.out);
		
		StringTokenizer st = new StringTokenizer(br.readLine()); //String tokenizer parses the line into tokens that are separated by whitespaces.
		pw.print(Integer.parseInt(st.nextToken()) + Integer.parseInt(st.nextToken()) + Integer.parseInt(st.nextToken()));
		pw.close();		
	}

}
