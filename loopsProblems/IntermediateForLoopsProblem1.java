package loopsProblems;

public class IntermediateForLoopsProblem1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        //Program: To Count Even Numbers Between 1 and 50
		System.out.println("The Even numbers between 1 to 50 are:");
		for(int i=1;i<=50;i++) {
			//Using Bitwise AND operator to check if the number is even
			if((i & 1) == 0) {
			  System.out.println(i);
			}
			
		}
	}

}
