package com.codegnan.patternexamples;

public class Diamondpattern {

	public static void main(String[] args) {
		int rows=5;
		//part 1 upper part of diamond 
		for(int i=1;i<=rows;i++) {//outer for loop for rows(1 to 5)
			//inner loop 1 print leading spaces.
			for(int j=1;j<=rows-i;j++) {
				System.out.print("  ");//two spaces
			}
			//inner for loopn2 print stars
			for(int k=1;k<=2*i-1;k++) {//2*i-1
				System.out.print("* ");
			}
			System.out.println();
		}
		//lower part of diamond
		for(int i=rows-1;i>=1;i--) {
			//inner for loop 1 print spaces
			for(int j=1;j<=rows-i;j++) {
				System.out.print("  ");
			}
			for(int k=1;k<=2*i-1;k++) {
				System.out.print("* ");
			}
			System.out.println();
		}	
				
	}
			
}

	


