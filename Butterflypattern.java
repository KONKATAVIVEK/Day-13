package com.codegnan.patternexamples;

public class Butterflypattern {

	public static void main(String[] args) {
		//upper part of butterfly
		int rows=5;
		for(int i=1;i<=rows;i++) {//outer for loop
			//inner loop1:print stars for left loop
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			//inner for loop 2:print the spaces btw leftwing and rightwing
			int spaces=2*(rows-i);
			for(int j=1;j<=spaces;j++) {
				System.out.print("  ");
			}
			//inner for loop 3:print stars as the right wing
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
			//lower part of  butterfly pattern
			for(int i=rows;i>=1;i--) {
				//inner for loop 1 as leftwing in bottom part
				for(int j=1;j<=i;j++) {
					System.out.print("* ");
				}
				//inner for loop 2 print spaces in bottom part
				int spaces=2 * (rows-i);
				for(int j=1;j<=spaces;j++) {
					System.out.print("  ");
				}
				//inner for  loop 3 print stars as right wing in botom part
				for(int j=1;j<=i;j++) {
					System.out.print("* ");
				}
				System.out.println();
				
				}
			}
		}

	


