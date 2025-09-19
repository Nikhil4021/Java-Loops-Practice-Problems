package loopsProblems;

import java.util.Scanner;

public class BasicForLoopProblem1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Program: To Print Multiplication Table of 5
				Scanner sc = new Scanner(System.in);
				String v;
				do {
				  
					System.out.println("Enter the number of which the multiplication table is to be printed: ");
				    int number = sc.nextInt();
				    sc.nextLine();//Removing the leftover newline in buffer;
				    
				    for(int i=1;i<=10;i++) {
					    System.out.println(number+" X "+i+" = "+(number*i));
				    }
				    
				
					System.out.println("To Continue enter 'yes' and to exist enter 'no'");
					v = sc.nextLine();
					
				} while(v.equalsIgnoreCase("yes"));
			    
				sc.close();
	}

}
/*correct program given by copilot
 * 
//Program to Print a table of the entered number
package forloopsbasics;

import java.util.Scanner;

public class MultiplicationTableInteractive {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Do you want to print a multiplication table? (yes/no): ");
            choice = sc.nextLine();

            if (choice.equalsIgnoreCase("yes")) {
                System.out.print("Enter the number: ");
                int number = sc.nextInt();
                sc.nextLine(); // Consume leftover newline

                for (int i = 1; i <= 10; i++) {
                    System.out.println(number + " x " + i + " = " + (number * i));
                }
            }

        } while (choice.equalsIgnoreCase("yes"));

        sc.close();
    }
}
*/