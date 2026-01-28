import java.util.Scanner;
class MainProgram2 {
	static int numberOfSubjects = 5;
	static int subject1Marks, subject2Marks, subject3Marks, subject4Marks, subject5Marks;
	static int[] subjectsMarks;
	
	static void takeInputs(){
		
		Scanner scanner= new Scanner(System.in);
		
		System.out.print("Enter Subject 1 Marks:");
		subject1Marks=scanner.nextInt();
		System.out.print("Enter Subject 2 Marks:");
		subject2Marks=scanner.nextInt();
		System.out.print("Enter Subject 3 Marks:");
		subject3Marks=scanner.nextInt();
		System.out.print("Enter Subject 4 Marks:");
		subject4Marks=scanner.nextInt();
		System.out.print("Enter Subject 5 Marks:");
		subject5Marks=scanner.nextInt();
	}
	static void storeMarks(){
		
		subjectsMarks=new int[]{subject1Marks, subject2Marks, subject3Marks, subject4Marks, subject5Marks};
	}
	static void findMaximumMarks(){
		int subjectNumber = 1;
		int maximumMarks = subjectsMarks[0];
		
		for(int index=1; index<subjectsMarks.length;index++){
			if(subjectsMarks[index]>maximumMarks){
				maximumMarks = subjectsMarks[index];
				subjectNumber=index+1;

			}
		}
		System.out.println("Maximum Marks: " + maximumMarks + " in Subject " + subjectNumber);
	}
	static void findMinimumMarks(){
		int subjectNumber = 1;
		int minimumMarks = subjectsMarks[0];
		
		for(int index=1; index<subjectsMarks.length;index++){
			if(subjectsMarks[index]<minimumMarks){
				minimumMarks = subjectsMarks[index];
				subjectNumber=index+1;

			}
		}
		System.out.println("Minimum Marks: " + minimumMarks + " in Subject " + subjectNumber);
	}
	
	
	static void printMarks(){
		for(int marks:subjectsMarks){
			System.out.println("Subject Marks: " + marks);
		}
	}
    	public static void main(String[] args){
         	takeInputs();
         	storeMarks();
         	printMarks();
		findMaximumMarks();
		findMinimumMarks();
	}
}