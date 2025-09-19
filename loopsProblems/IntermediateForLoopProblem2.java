package loopsProblems;

import java.util.Scanner;

public class IntermediateForLoopProblem2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        //Program: To Reverse a String -
		//Given a string, use a for loop to print its characters in reverse order
		//e.g. Nikhil should be printed as lihkiN
		//Make this program a generic program which will take input of the string.
		Scanner sc = new Scanner(System.in);
		
		
		
		String c="";
		
		//Using the CharAt() which gives the character present at the given index in the function
		// s.CharAt(0) will give the first character present in the String
		do {
			System.out.print("Enter the String to be Reversed:");
			String s = sc.nextLine();
			String reversed=""; //this variable was declared outside the do while loop so the previous output was also getting printed
		    for(int i=s.length()-1;i>=0;i--) {  //because i didn't enter -1 in initialization was getting index out of bound error
			   reversed = reversed + s.charAt(i);
			                            //i was trying to print the output inside the loop 
			                           //so was getting the output as 
			                      //  llilihlihklihkilihkiN   
		}
		System.out.println(reversed);
		System.out.print("If want to continue then enter 'yes' or else 'no':");
	    c = sc.nextLine();
		} while(c.equals("yes"));
		
		sc.close();
	}

}
