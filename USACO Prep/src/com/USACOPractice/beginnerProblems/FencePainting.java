/**
 * 
 */
package com.USACOPractice.beginnerProblems;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.BufferedWriter;
import java.io.FileWriter;

import java.util.StringTokenizer;

/**
 * 
 */
public class FencePainting {

	/**
	 * @param args
	 */
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		BufferedReader br = new BufferedReader(new FileReader("paint.in"));
		PrintWriter pw = new PrintWriter(new BufferedWriter (new FileWriter("paint.out")));
		StringTokenizer st = new StringTokenizer(br.readLine());
		short min = Short.parseShort(st.nextToken());
		short max = Short.parseShort(st.nextToken());
		st = new StringTokenizer(br.readLine());
		short temp = Short.parseShort(st.nextToken());
		min = (min > temp) ? temp : min;
		temp = Short.parseShort(st.nextToken());
		max = (max > temp) ? max : temp;
		pw.print(max-min);
		pw.close();
	}
	
	/*
	 * Mistake log: Forgot that there might not be any overlap
	 * Remember that it's labelled from 0-100, but there are only 99 intervals, so  you could have a 100 element array represent each interval.
	 */

}
