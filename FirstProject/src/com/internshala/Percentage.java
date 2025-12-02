package com.internshala;

public class Percentage {

	public static void main(String[] args) {
		int per=90;
		if(per>90 &&per<100) {
			System.out.println("Grade A");
		}
		else if(per>80 && per<=90) {   
        	System.out.println("Grade B");
        }
		else if(per>70 && per<=80) {
        	System.out.println("Grade C");
        }
		else {
			System.out.println("Grade D");
		}
	}

}
