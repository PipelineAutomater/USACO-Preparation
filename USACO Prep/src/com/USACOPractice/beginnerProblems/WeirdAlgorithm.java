/**
 * 
 */
package com.USACOPractice.beginnerProblems;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.InputStreamReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;

import java.util.StringTokenizer;

/**
 * 
 */
public class WeirdAlgorithm extends PrintWriter {

	private BufferedReader br;
	private StringTokenizer st;
	
	public WeirdAlgorithm() {
		this(System.in, System.out);
	}
	
	public WeirdAlgorithm(InputStream i, OutputStream o) {
		super(o);
		this.br = new BufferedReader(new InputStreamReader(i));
	}
	
	//USACO-style file names
	public WeirdAlgorithm(String problemName) throws IOException {
		super(new BufferedWriter (new FileWriter(problemName + ".out")));
		this.br = new BufferedReader(new FileReader(problemName + ".out"));
	}
	
	//returns null if no more input
	public String next() {
		try {
			while (this.st == null || !this.st.hasMoreTokens())
				this.st = new StringTokenizer(this.br.readLine());
			return st.nextToken();
		} catch (Exception e) {}
			return null;
	}
	
	public int nextInt() {return Integer.parseInt(this.next());}
	public double nextDouble() {return Double.parseDouble(this.next());}
	public long nextLong() {return Long.parseLong(this.next());}
	
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WeirdAlgorithm wa = new WeirdAlgorithm();
		long in = wa.nextLong();
		while (in != 1) {
			if (in % 2 == 0) {
				in/=2;
			} else {
				in = in * 3 + 1;
			}
			wa.print(in + " ");
		}
		wa.close();
	}
	
	/*
	 * Mistake log entry: didn't read the prompt correctly and forgot to print out the first number (so line 69 should be moved to the beginning of the loop)
	 * Problem required the use of long
	 */

}
