package com.nit.patterns;
/*
     *
    **
   ***
  ****
 *****
 
 **/
public class Left_Aligned_Right_Angled_Triangle_Star_Pattern {

	public static void main(String[] args) {
	int n = 5;
		for(int i=0; i<n; i++) {
			//For space
			for(int j =0; j<n-i; j++) {
				System.out.print(" ");
			}
			
			//For *
			for(int j=0; j<=i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
